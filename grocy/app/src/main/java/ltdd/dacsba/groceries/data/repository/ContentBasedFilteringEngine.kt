package ltdd.dacsba.groceries.data.repository

import ltdd.dacsba.groceries.data.model.Product
import kotlin.math.sqrt


object ContentBasedFilteringEngine {
    fun calculateSimilarity(userTags: Set<String>, productTags: List<String>): Double {
        if (userTags.isEmpty() || productTags.isEmpty()) return 0.0

        val uList = userTags.toList()
        val n = uList.size
        //Bước 1: định dạng Vector
        val vectorU = DoubleArray(n) { 1.0 }
        val vectorP = DoubleArray(n) { 0.0 }
        for (i in 0 until n) {
            val tag = uList[i]
            if (productTags.contains(tag)) {
                vectorP[i] = 1.0
            }
        }

        //Bước 2: tính độ tương đồng
        var dotProduct = 0.0
        for (i in 0 until n) {
            dotProduct += vectorU[i] * vectorP[i]
        }

        //|U|
        var sumUSq = 0.0
        for (i in 0 until n) {
            sumUSq += vectorU[i] * vectorU[i]
        }
        val magU = sqrt(sumUSq)

        //|P|
        var sumPSq = 0.0
        for (i in 0 until n) {
            sumPSq += vectorP[i] * vectorP[i]
        }
        val magP = sqrt(sumPSq)

        if (magU == 0.0 || magP == 0.0) return 0.0

        return dotProduct / (magU * magP)
    }

    /*
     Xếp hạng danh sách sản phẩm theo độ tương đồng giảm dần.
     @return Danh sách sản phẩm được sắp xếp theo độ tương đồng giảm dần (> 0.0)
     */
    fun rankProducts(
        userTags: Set<String>,
        candidateProducts: List<Product>
    ): List<Pair<Product, Double>> {
        if (userTags.isEmpty()) return emptyList()

        //Bước 3: tính xếp hạng
        return candidateProducts
            .map { product ->
                val similarity = calculateSimilarity(userTags, product.tags)

                val popularityWeight = kotlin.math.log10(product.soldCount.toDouble() + 1.0)

                val finalScore = similarity + product.ratingAverage + popularityWeight

                product to finalScore
            }
            .filter { (product, _) -> calculateSimilarity(userTags, product.tags) > 0.0 }
            .sortedByDescending { (_, finalScore) -> finalScore }
    }
}
