package com.example.pr26.data.fake

import com.example.pr26.R
import com.example.pr26.data.model.Category
import com.example.pr26.data.model.OnboardingItem
import com.example.pr26.data.model.Product

object FakeData {

    val onboardingItems = listOf(
        OnboardingItem(
            imageRes = R.drawable.sneakers_with_leg,
            title = "Добро пожаловать",
            description = "Лучшие кроссовки в одном приложении"
        ),
        OnboardingItem(
            imageRes = R.drawable.sneakers_2,
            title = "Выбирайте",
            description = "Популярные модели и новинки"
        ),
        OnboardingItem(
            imageRes = R.drawable.sneakers_3,
            title = "Покупайте",
            description = "Быстрое оформление заказа"
        )
    )

    val categories = listOf(
        Category(1, "Все"),
        Category(2, "Бег"),
        Category(3, "Спорт"),
        Category(4, "Повседневные"),
        Category(5, "Outdoor"),
        Category(6, "Баскетбол"),
        Category(7, "Аксессуары"),
        Category(8, "Одежда")
    )

    val products = listOf(
        Product(
            id = 1,
            title = "Nike Jordan",
            category = "Бег",
            price = 302.00,
            imageRes = R.drawable.sneakers_1,
            isPopular = true
        ),
        Product(
            id = 2,
            title = "Nike Air Max",
            category = "Спорт",
            price = 250.00,
            imageRes = R.drawable.sneakers_2,
            isPopular = true
        ),
        Product(
            id = 3,
            title = "Nike Club Max",
            category = "Повседневные",
            price = 180.00,
            imageRes = R.drawable.sneakers_3
        ),
        Product(
            id = 4,
            title = "Nike Air Max",
            category = "Outdoor",
            price = 280.00,
            imageRes = R.drawable.sneakers_1,
            isPopular = true
        ),
        Product(
            id = 5,
            title = "Nike Air Max",
            category = "Outdoor",
            price = 260.00,
            imageRes = R.drawable.sneakers_2
        ),
        Product(
            id = 6,
            title = "Nike Pegasus Trail",
            category = "Бег",
            price = 340.00,
            imageRes = R.drawable.sneakers_3,
            isPopular = true
        ),
        Product(
            id = 7,
            title = "Adidas Forum Low",
            category = "Повседневные",
            price = 220.00,
            imageRes = R.drawable.sneakers_1
        ),
        Product(
            id = 8,
            title = "Puma RS-X",
            category = "Спорт",
            price = 210.00,
            imageRes = R.drawable.sneakers_2
        ),
        Product(
            id = 9,
            title = "New Balance 574",
            category = "Повседневные",
            price = 235.00,
            imageRes = R.drawable.sneakers_3,
            isPopular = true
        ),
        Product(
            id = 10,
            title = "Nike LeBron Witness",
            category = "Баскетбол",
            price = 390.00,
            imageRes = R.drawable.sneakers_1
        ),
        Product(
            id = 11,
            title = "Jordan One Take",
            category = "Баскетбол",
            price = 360.00,
            imageRes = R.drawable.sneakers_2,
            isPopular = true
        ),
        Product(
            id = 12,
            title = "Reebok Club C",
            category = "Повседневные",
            price = 190.00,
            imageRes = R.drawable.sneakers_3
        ),
        Product(
            id = 13,
            title = "Спортивная сумка",
            category = "Аксессуары",
            price = 85.00,
            imageRes = R.drawable.product_bag
        ),
        Product(
            id = 14,
            title = "Набор носков",
            category = "Аксессуары",
            price = 35.00,
            imageRes = R.drawable.product_socks
        ),
        Product(
            id = 15,
            title = "Худи Training",
            category = "Одежда",
            price = 145.00,
            imageRes = R.drawable.product_hoodie,
            isPopular = true
        ),
        Product(
            id = 16,
            title = "Футболка Run",
            category = "Одежда",
            price = 70.00,
            imageRes = R.drawable.product_tshirt
        )
    )
}

