package com.example.data.model

enum class WordCategory(
    val id: String,
    val titleUz: String,
    val descriptionUz: String
) {
    HAYVONLAR("hayvonlar", "Hayvonlar", "Yovvoyi va uy jonivorlari"),
    MEVALAR("mevalar", "Mevalar", "Bog‘ va poliz ne’matlari"),
    KASBLAR("kasblar", "Kasblar", "Turli soha ustalari"),
    SHAHARLAR("shaharlar", "Shaharlar", "O‘zbekiston shaharlari"),
    TABIAT("tabiat", "Tabiat", "Atrof-muhit va hodisalar");

    companion object {
        fun fromId(id: String): WordCategory {
            return entries.firstOrNull { it.id == id } ?: HAYVONLAR
        }
    }
}

data class WordEntry(
    val word: String,
    val category: WordCategory,
    val hint: String
)

object WordBank {
    val entries: List<WordEntry> = listOf(
        // Hayvonlar (18)
        WordEntry("YO‘LBARS", WordCategory.HAYVONLAR, "Chiziqli yirik yirtqich mushuksimon hayvon"),
        WordEntry("SHER", WordCategory.HAYVONLAR, "Hayvonlar shohi deb ataladigan yirtqich"),
        WordEntry("QALDIRG‘OCH", WordCategory.HAYVONLAR, "Bahor darakchisi bo‘lgan chaqqon qush"),
        WordEntry("CHUMOLI", WordCategory.HAYVONLAR, "Mehnatkash va jamoa bo‘lib yashovchi hasharot"),
        WordEntry("TOSHBAQA", WordCategory.HAYVONLAR, "Ustida qattiq kosasi bor sekin yuruvchi jonivor"),
        WordEntry("QUYON", WordCategory.HAYVONLAR, "Uzun quloqli va tez yuguradigan jonivor"),
        WordEntry("TULKI", WordCategory.HAYVONLAR, "Ayyorligi bilan mashhur malla hayvon"),
        WordEntry("SHUNQOR", WordCategory.HAYVONLAR, "Baland osmonda uchadigan ovchi qush"),
        WordEntry("G‘OZ", WordCategory.HAYVONLAR, "Suvda suzadigan uzun bo‘yinli parranda"),
        WordEntry("BURGUT", WordCategory.HAYVONLAR, "Tog‘larda yashaydigan qudratli yirtqich qush"),
        WordEntry("BO‘RI", WordCategory.HAYVONLAR, "To‘da bo‘lib yashaydigan kulrang yirtqich"),
        WordEntry("TIMSOH", WordCategory.HAYVONLAR, "Daryoda yashaydigan tishli sudralib yuruvchi"),
        WordEntry("CHAYON", WordCategory.HAYVONLAR, "Cho‘lda yashaydigan zaharli dumli hasharot"),
        WordEntry("TOVUS", WordCategory.HAYVONLAR, "Rang-barang va chiroyli dumli qush"),
        WordEntry("OLMAXON", WordCategory.HAYVONLAR, "Daraxtda yashaydigan yong‘oqsevar jonivor"),
        WordEntry("KARKIDON", WordCategory.HAYVONLAR, "Burnida shoxi bor yirik hayvon"),
        WordEntry("OQQUV", WordCategory.HAYVONLAR, "Oppoq va nafis bo‘yinli suv qushi"),
        WordEntry("KIYIK", WordCategory.HAYVONLAR, "Shoxli va chaqqon o‘rmon hayvoni"),

        // Mevalar (18)
        WordEntry("ANOR", WordCategory.MEVALAR, "Ichida qizil donachalari ko‘p foydali meva"),
        WordEntry("OLMA", WordCategory.MEVALAR, "Eng mashhur, qizil yoki yashil bog‘ mevasi"),
        WordEntry("O‘RIK", WordCategory.MEVALAR, "Yoz boshida pishadigan sariq, shirin meva"),
        WordEntry("SHAFTOLI", WordCategory.MEVALAR, "Tukli po‘stloqli xushbo‘y va shirin meva"),
        WordEntry("GILOS", WordCategory.MEVALAR, "Yozda pishadigan qizil, shirin mayda meva"),
        WordEntry("UZUM", WordCategory.MEVALAR, "Shingil bo‘lib o‘sadigan meva"),
        WordEntry("QOVUN", WordCategory.MEVALAR, "O‘zbekistonning xushbo‘y va shirin poliz mevasi"),
        WordEntry("TARVUZ", WordCategory.MEVALAR, "Yashil po‘stloqli, ichi qizil suvli poliz mevasi"),
        WordEntry("BEHI", WordCategory.MEVALAR, "Kuzda pishadigan xushbo‘y va sariq meva"),
        WordEntry("OLCHA", WordCategory.MEVALAR, "Nordon-shirin ta’mli to‘q qizil meva"),
        WordEntry("ANJIR", WordCategory.MEVALAR, "Yumshoq va juda shirin, mayda urug‘li meva"),
        WordEntry("XURMO", WordCategory.MEVALAR, "Kuzda pishadigan to‘q sariq meva"),
        WordEntry("LIMON", WordCategory.MEVALAR, "Choyga solinadigan sariq va nordon sitrus"),
        WordEntry("QULUPNAY", WordCategory.MEVALAR, "Bahorda pishadigan qizil va xushbo‘y rezavor"),
        WordEntry("OLXO‘RI", WordCategory.MEVALAR, "Binafsharang yoki sariq danakli meva"),
        WordEntry("MANDARIN", WordCategory.MEVALAR, "Po‘stlog‘i oson archiladigan qishki sitrus"),
        WordEntry("BANAN", WordCategory.MEVALAR, "Sariq po‘stloqli uzun tropik meva"),
        WordEntry("MALINA", WordCategory.MEVALAR, "Qizil rangli xushbo‘y bog‘ rezavori"),

        // Kasblar (18)
        WordEntry("SHIFOKOR", WordCategory.KASBLAR, "Bemorlarni davolovchi tibbiyot mutaxassisi"),
        WordEntry("O‘QITUVCHI", WordCategory.KASBLAR, "Maktabda bolalarga bilim beruvchi ustoz"),
        WordEntry("MUHANDIS", WordCategory.KASBLAR, "Texnika va inshootlarni loyihalaydigan mutaxassis"),
        WordEntry("DASTURCHI", WordCategory.KASBLAR, "Kompyuter va mobil ilovalar yaratuvchi mutaxassis"),
        WordEntry("DURADGOR", WordCategory.KASBLAR, "Yog‘ochdan eshik, rom va jihoz yasovchi usta"),
        WordEntry("QURUVCHI", WordCategory.KASBLAR, "Binolar va uylar barpo etuvchi kasb egasi"),
        WordEntry("OSHPAZ", WordCategory.KASBLAR, "Mazali taomlar tayyorlovchi usta"),
        WordEntry("CHAVANDOZ", WordCategory.KASBLAR, "Ot minish va poyga musobaqalari ustasi"),
        WordEntry("BOG‘BON", WordCategory.KASBLAR, "Daraxt va gullarni parvarish qiluvchi inson"),
        WordEntry("TIKUVCHI", WordCategory.KASBLAR, "Matodan kiyim tikuvchi hunarmand"),
        WordEntry("HAYDOVCHI", WordCategory.KASBLAR, "Avtomobil yoki transport boshqaruvchi mutaxassis"),
        WordEntry("UCHUVCHI", WordCategory.KASBLAR, "Samolyotni boshqaruvchi osmon kasbi egasi"),
        WordEntry("RASSOM", WordCategory.KASBLAR, "Bo‘yoq va mo‘yqalam bilan surat chizuvchi ijodkor"),
        WordEntry("JURNALIST", WordCategory.KASBLAR, "Yangiliklar va maqolalar tayyorlovchi muxbir"),
        WordEntry("TARJIMON", WordCategory.KASBLAR, "Bir tildan boshqa tilga tarjima qiluvchi mutaxassis"),
        WordEntry("HISOBCHI", WordCategory.KASBLAR, "Moliya va hisob-kitoblarni yurituvchi xodim"),
        WordEntry("KULOL", WordCategory.KASBLAR, "Loydan ko‘za va idish yasovchi an’anaviy usta"),
        WordEntry("SARTAROSH", WordCategory.KASBLAR, "Soch va soqolni tartibga keltiruvchi usta"),

        // Shaharlar (15)
        WordEntry("TOSHKENT", WordCategory.SHAHARLAR, "O‘zbekistonning poytaxti va eng yirik shahri"),
        WordEntry("SAMARQAND", WordCategory.SHAHARLAR, "Registon maydoni bilan mashhur qadimiy shahar"),
        WordEntry("BUXORO", WordCategory.SHAHARLAR, "Minorai Kalon va ko‘hna madrasalar shahri"),
        WordEntry("XIVA", WordCategory.SHAHARLAR, "Ichan qal’a muzey-qo‘riqxonasi joylashgan shahar"),
        WordEntry("ANDIJON", WordCategory.SHAHARLAR, "Farg‘ona vodiysining sharqiy qismidagi shahar"),
        WordEntry("FARG‘ONA", WordCategory.SHAHARLAR, "Chiroyli chinorlari bilan tanilgan vodiy shahri"),
        WordEntry("NAMANGAN", WordCategory.SHAHARLAR, "Gullar bayrami bilan mashhur shahar"),
        WordEntry("QARSHI", WordCategory.SHAHARLAR, "Qashqadaryo viloyatining ma’muriy markazi"),
        WordEntry("TERMIZ", WordCategory.SHAHARLAR, "Amudaryo bo‘yidagi eng janubiy qadimiy shahar"),
        WordEntry("NUKUS", WordCategory.SHAHARLAR, "Savitskiy muzeyi bilan tanilgan Qoraqalpog‘iston markazi"),
        WordEntry("QO‘QON", WordCategory.SHAHARLAR, "Xudoyorxon saroyi joylashgan tarixiy shahar"),
        WordEntry("SHAHRISABZ", WordCategory.SHAHARLAR, "Amir Temur tug‘ilgan yashil shahar"),
        WordEntry("MARG‘ILON", WordCategory.SHAHARLAR, "Atlas va adras matolari vatani"),
        WordEntry("NAVOIY", WordCategory.SHAHARLAR, "Ulug‘ shoir nomi bilan atalgan sanoat shahri"),
        WordEntry("JIZZAX", WordCategory.SHAHARLAR, "Zomin tog‘lariga tutash viloyat markazi"),

        // Tabiat (15)
        WordEntry("SHARSHARA", WordCategory.TABIAT, "Baland qoyadan shovullab tushadigan suv"),
        WordEntry("CHASHMA", WordCategory.TABIAT, "Yerdan qaynab chiqadigan musaffo buloq suvi"),
        WordEntry("YOMG‘IR", WordCategory.TABIAT, "Bulutlardan yerga yog‘adigan suv tomchilari"),
        WordEntry("SHABADA", WordCategory.TABIAT, "Yengil va yoqimli esadigan shamol"),
        WordEntry("O‘RMON", WordCategory.TABIAT, "Qalin daraxtlar o‘sadigan tabiiy hudud"),
        WordEntry("QUYOSH", WordCategory.TABIAT, "Yerga yorug‘lik va issiqlik beruvchi yulduz"),
        WordEntry("YULDUZ", WordCategory.TABIAT, "Tungi osmonda miltillab ko‘rinadigan osmon jismi"),
        WordEntry("DARYO", WordCategory.TABIAT, "Katta oqim bilan oqadigan tabiiy suv yo‘li"),
        WordEntry("TOG‘", WordCategory.TABIAT, "Yerdan baland ko‘tarilgan qoyali relyef shakli"),
        WordEntry("SAHRO", WordCategory.TABIAT, "Qumli va kam suvli keng hudud"),
        WordEntry("KAMALAK", WordCategory.TABIAT, "Yomg‘irdan keyin osmonda chiqadigan yetti rangli yoy"),
        WordEntry("BULUT", WordCategory.TABIAT, "Osmonda suzib yuradigan suv bug‘i to‘plami"),
        WordEntry("CHAMAN", WordCategory.TABIAT, "Gullarga burkangan go‘zal bog‘"),
        WordEntry("SOHIL", WordCategory.TABIAT, "Dengiz yoki ko‘lning quruqlik bilan tutash qismi"),
        WordEntry("OSMON", WordCategory.TABIAT, "Yer ustidagi cheksiz moviy fazo")
    )

    fun wordsForCategory(category: WordCategory): List<WordEntry> {
        return entries.filter { it.category == category }
    }

    fun countForCategory(category: WordCategory): Int {
        return entries.count { it.category == category }
    }
}
