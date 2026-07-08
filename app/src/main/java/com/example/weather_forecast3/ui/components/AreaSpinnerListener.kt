package com.example.weather_forecast3.ui.components

import android.widget.AdapterView
import com.example.weather_forecast3.ui.WeatherViewModel

class AreaSpinnerListener(private val viewModel: WeatherViewModel) : AdapterView.OnItemSelectedListener {

    override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, pos: Int, id: Long) {
        val areaCode = when (pos) {
            // 東北地方
            0 -> "020000" // 青森県
            1 -> "030000" // 岩手県
            2 -> "040000" // 宮城県
            3 -> "050000" // 秋田県
            4 -> "060000" // 山形県
            5 -> "070000" // 福島県
            // 関東甲信地方
            6 -> "080000" // 茨城県
            7 -> "090000" // 栃木県
            8 -> "100000" // 群馬県
            9 -> "110000" // 埼玉県
            10 -> "120000" // 千葉県
            11 -> "130000" // 東京都
            12 -> "140000" // 神奈川県
            13 -> "190000" // 山梨県
            14 -> "200000" // 長野県
            // 東海地方
            15 -> "210000" // 岐阜県
            16 -> "220000" // 静岡県
            17 -> "230000" // 愛知県
            18 -> "240000" // 三重県
            // 北陸地方
            19 -> "150000" // 新潟県
            20 -> "160000" // 富山県
            21 -> "170000" // 石川県
            22 -> "180000" // 福井県
            // 近畿地方
            23 -> "250000" // 滋賀県
            24 -> "260000" // 京都府
            25 -> "270000" // 大阪府
            26 -> "280000" // 兵庫県
            27 -> "290000" // 奈良県
            28 -> "300000" // 和歌山県
            // 中国地方
            29 -> "310000" // 鳥取県
            30 -> "320000" // 島根県
            31 -> "330000" // 岡山県
            32 -> "340000" // 広島県
            // 四国地方
            33 -> "360000" // 徳島県
            34 -> "370000" // 香川県
            35 -> "380000" // 愛媛県
            36 -> "390000" // 高知県
            // 九州地方
            37 -> "350000" // 山口県
            38 -> "400000" // 福岡県
            39 -> "410000" // 佐賀県
            40 -> "420000" // 長崎県
            41 -> "430000" // 熊本県
            42 -> "440000" // 大分県
            43 -> "450000" // 宮崎県
            44 -> "460100" // 鹿児島県

            else -> ""
        }
        viewModel.fetchForecast(areaCode)
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {
        // Implementation for when nothing is selected
    }
}