package com.example.smartfood

object RestaurantData {

    val restaurants = listOf(
        Restaurant(
            name = "McDonald's",
            image = R.drawable.mcdonalds,
            description = "McDonald's is one of the world's most famous fast-food chains. It is well known for its juicy burgers, crispy fries, and refreshing drinks. The restaurant offers quick service, affordable prices, and a consistent taste loved by millions of customers around the world.",
            rating = 4.5,
            time = "20-30 min",
            categories = "Burger • Fast Food"
        ),
        Restaurant(
            name = "KFC",
            image = R.drawable.kfc,
            description = "KFC specializes in delicious fried chicken prepared with a unique blend of secret herbs and spices. The menu includes crispy chicken buckets, sandwiches, and tasty sides, making it a favorite destination for chicken lovers.",
            rating = 4.4,
            time = "25-35 min",
            categories = "Chicken • Fast Food"
        ),
        Restaurant(
            name = "Pizza Hut",
            image = R.drawable.pizzahut,
            description = "Pizza Hut is famous for its wide variety of pizzas, made with fresh dough, rich tomato sauce, and quality toppings. The restaurant also offers pasta, sides, and desserts, perfect for family meals and group orders.",
            rating = 4.6,
            time = "30-40 min",
            categories = "Pizza • Italian"
        ),
        Restaurant(
            name = "Burger King",
            image = R.drawable.burgerking,
            description = "Burger King is known for its flame-grilled burgers, especially the iconic Whopper. The restaurant focuses on bold flavors, generous portions, and customizable meals to satisfy every burger fan.",
            rating = 4.3,
            time = "20-30 min",
            categories = "Burger • Fast Food"
        ),
        Restaurant(
            name = "Subway",
            image = R.drawable.subway,
            description = "Subway offers fresh and healthy sandwiches made right in front of you. Customers can choose their bread, vegetables, sauces, and proteins, making it an excellent option for a quick and nutritious meal.",
            rating = 4.2,
            time = "15-25 min",
            categories = "Sandwich • Healthy"
        )
    )
}
