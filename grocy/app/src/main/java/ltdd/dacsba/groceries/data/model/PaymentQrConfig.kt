package ltdd.dacsba.groceries.data.model

import java.net.URLEncoder


data class PaymentQrConfig(
    val bankId: String = "MB",
    val accountNo: String = "0123456789",// Số tài khoản demo
    val accountName: String = "TAUT SHOP DEMO",// Tên chủ tài khoản demo
    val template: String = "compact2" // compact | compact2 | qr_only | print
) {

    fun buildQrImageUrl(amount: Long, addInfo: String): String {
        val encodedInfo = URLEncoder.encode(addInfo, "UTF-8")
        val encodedName = URLEncoder.encode(accountName, "UTF-8")
        return "https://img.vietqr.io/image/$bankId-$accountNo-$template.png" +
                "?amount=$amount" +
                "&addInfo=$encodedInfo" +
                "&accountName=$encodedName"
    }

    companion object { val DEFAULT = PaymentQrConfig()
    }
}
