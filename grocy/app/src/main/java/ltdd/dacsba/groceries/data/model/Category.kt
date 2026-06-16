package ltdd.dacsba.groceries.data.model

data class Category(
    val categoryId: String = "",
    val categoryName: String = "",
    val availableUnits: List<String> = emptyList()
) {
    companion object {
        // Danh sách category cố định, có thể mở rộng hoặc load từ Firestore
        val defaultCategories = listOf(
            Category(
                categoryId = "fresh_fruit",
                categoryName = "Trái cây tươi",
                availableUnits = listOf("kg", "g", "hộp", "túi", "quả")
            ),
            Category(
                categoryId = "fresh_veggie",
                categoryName = "Rau củ tươi",
                availableUnits = listOf("kg", "g", "bó", "túi", "mớ")
            ),
            Category(
                categoryId = "meat_seafood",
                categoryName = "Thịt & hải sản",
                availableUnits = listOf("kg", "g", "miếng", "con", "hộp")
            ),
            Category(
                categoryId = "dairy_egg",
                categoryName = "Sữa & trứng",
                availableUnits = listOf("hộp", "chai", "lốc", "vỉ", "cái")
            ),
            Category(
                categoryId = "bakery",
                categoryName = "Bánh & ngũ cốc",
                availableUnits = listOf("ổ", "hộp", "túi", "gói", "kg")
            ),
            Category(
                categoryId = "beverage",
                categoryName = "Đồ uống",
                availableUnits = listOf("chai", "lon", "lốc", "thùng", "hộp")
            ),
            Category(
                categoryId = "condiment",
                categoryName = "Gia vị & nước chấm",
                availableUnits = listOf("chai", "hộp", "gói", "kg", "g")
            ),
            Category(
                categoryId = "frozen",
                categoryName = "Thực phẩm đông lạnh",
                availableUnits = listOf("kg", "g", "hộp", "túi", "gói")
            ),
            Category(
                categoryId = "snack",
                categoryName = "Đồ ăn vặt",
                availableUnits = listOf("gói", "hộp", "túi", "cái", "lốc")
            ),
            Category(
                categoryId = "organic",
                categoryName = "Hữu cơ & sạch",
                availableUnits = listOf("kg", "g", "túi", "bó", "hộp")
            )
        )

        // Tất cả các đơn vị phổ biến (dùng khi chưa chọn category)
        val allUnits = listOf("kg", "g", "lít", "ml", "hộp", "chai", "gói", "túi", "lon", "lốc", "bó", "quả", "cái", "con", "miếng", "thùng")
    }
}
