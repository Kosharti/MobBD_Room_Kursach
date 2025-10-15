package org.example.project

val stocks = listOf(
    Stock(
        id = 1,
        iconRes = R.drawable.mts,
        name = "МТС",
        stockName = "MTSS",
        price = 228.45,
        growthPercentage = 5.45,
        infoData = StockInfoData(
            buyPercentage = 75,
            sellPercentage = 9,
            spotPercentage = 10,
            holdPercentage = 11,
            buyPrice = "2200₽ (2.8%)",
            sellPrice = "739₽ (0.9%)",
            spotPrice = "362.45₽",
            holdPrice = "232.87₽"
        )
    ),
    Stock(
        id = 2,
        iconRes = R.drawable.vkontakte,
        name = "ВК",
        stockName = "VKCO",
        price = 266.8,
        growthPercentage = 2.50,
        infoData = StockInfoData(
            buyPercentage = 68,
            sellPercentage = 12,
            spotPercentage = 8,
            holdPercentage = 12,
            buyPrice = "1950₽ (2.1%)",
            sellPrice = "820₽ (1.2%)",
            spotPrice = "298.75₽",
            holdPrice = "189.45₽"
        )
    ),
    Stock(
        id = 3,
        iconRes = R.drawable.sber,
        name = "Сбер Банк",
        stockName = "SBER",
        price = 313.38,
        growthPercentage = 1.64,
        infoData = StockInfoData(
            buyPercentage = 70,
            sellPercentage = 9,
            spotPercentage = 10,
            holdPercentage = 11,
            buyPrice = "3862₽ (2.5%)",
            sellPrice = "739₽ (0.9%)",
            spotPrice = "362.45₽",
            holdPrice = "232.87₽"
        )
    ),
    Stock(
        id = 4,
        iconRes = R.drawable.yandex,
        name = "Яндекс",
        stockName = "YDEX",
        price = 4038.5,
        growthPercentage = -0.38,
        infoData = StockInfoData(
            buyPercentage = 55,
            sellPercentage = 25,
            spotPercentage = 12,
            holdPercentage = 8,
            buyPrice = "12500₽ (1.8%)",
            sellPrice = "2840₽ (2.1%)",
            spotPrice = "895.60₽",
            holdPrice = "452.30₽"
        )
    ),
    Stock(
        id = 5,
        iconRes = R.drawable.lukojl,
        name = "ЛУКОЙЛ",
        stockName = "LKOH",
        price = 6383.5,
        growthPercentage = -3.81,
        infoData = StockInfoData(
            buyPercentage = 45,
            sellPercentage = 35,
            spotPercentage = 15,
            holdPercentage = 5,
            buyPrice = "18500₽ (1.2%)",
            sellPrice = "7520₽ (2.8%)",
            spotPrice = "1245.80₽",
            holdPrice = "683.90₽"
        )
    ),
    Stock(
        id = 6,
        iconRes = R.drawable.magnit,
        name = "Магнит",
        stockName = "MGNT",
        price = 585.0,
        growthPercentage = -13.75,
        infoData = StockInfoData(
            buyPercentage = 35,
            sellPercentage = 45,
            spotPercentage = 12,
            holdPercentage = 8,
            buyPrice = "2850₽ (0.8%)",
            sellPrice = "1520₽ (3.2%)",
            spotPrice = "425.75₽",
            holdPrice = "298.45₽"
        )
    ),
    // Новые акции
    Stock(
        id = 7,
        iconRes = R.drawable.gazprom,
        name = "Газпром",
        stockName = "GAZP",
        price = 158.92,
        growthPercentage = 0.85,
        infoData = StockInfoData(
            buyPercentage = 65,
            sellPercentage = 15,
            spotPercentage = 12,
            holdPercentage = 8,
            buyPrice = "2850₽ (1.5%)",
            sellPrice = "920₽ (1.8%)",
            spotPrice = "175.20₽",
            holdPrice = "142.65₽"
        )
    ),
    Stock(
        id = 8,
        iconRes = R.drawable.nornikel,
        name = "Норникель",
        stockName = "GMKN",
        price = 14280.5,
        growthPercentage = 2.25,
        infoData = StockInfoData(
            buyPercentage = 58,
            sellPercentage = 22,
            spotPercentage = 13,
            holdPercentage = 7,
            buyPrice = "32500₽ (1.8%)",
            sellPrice = "12800₽ (2.3%)",
            spotPrice = "15200.75₽",
            holdPrice = "13245.80₽"
        )
    ),
    Stock(
        id = 9,
        iconRes = R.drawable.vtb,
        name = "ВТБ",
        stockName = "VTBR",
        price = 0.02645,
        growthPercentage = 1.15,
        infoData = StockInfoData(
            buyPercentage = 72,
            sellPercentage = 8,
            spotPercentage = 14,
            holdPercentage = 6,
            buyPrice = "0.035₽ (2.2%)",
            sellPrice = "0.022₽ (1.5%)",
            spotPrice = "0.028₽",
            holdPrice = "0.025₽"
        )
    ),
    Stock(
        id = 10,
        iconRes = R.drawable.tatneft,
        name = "Татнефть",
        stockName = "TATN",
        price = 682.4,
        growthPercentage = -1.25,
        infoData = StockInfoData(
            buyPercentage = 48,
            sellPercentage = 28,
            spotPercentage = 16,
            holdPercentage = 8,
            buyPrice = "1850₽ (1.1%)",
            sellPrice = "950₽ (2.4%)",
            spotPrice = "725.60₽",
            holdPrice = "645.30₽"
        )
    ),
    Stock(
        id = 11,
        iconRes = R.drawable.rosseti,
        name = "Россети",
        stockName = "RSTI",
        price = 0.685,
        growthPercentage = 0.44,
        infoData = StockInfoData(
            buyPercentage = 62,
            sellPercentage = 18,
            spotPercentage = 12,
            holdPercentage = 8,
            buyPrice = "0.85₽ (1.9%)",
            sellPrice = "0.58₽ (1.2%)",
            spotPrice = "0.72₽",
            holdPrice = "0.65₽"
        )
    ),
    Stock(
        id = 12,
        iconRes = R.drawable.mmk,
        name = "ММК",
        stockName = "MAGN",
        price = 45.88,
        growthPercentage = -2.15,
        infoData = StockInfoData(
            buyPercentage = 42,
            sellPercentage = 38,
            spotPercentage = 13,
            holdPercentage = 7,
            buyPrice = "125₽ (0.9%)",
            sellPrice = "65₽ (3.1%)",
            spotPrice = "48.25₽",
            holdPrice = "42.15₽"
        )
    )
)