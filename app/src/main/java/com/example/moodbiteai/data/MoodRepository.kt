package com.example.moodbiteai.data

object MoodRepository {
    val moods = listOf(
        MoodData(
            moodName = "Happy / Excited",
            foods = listOf(
                FoodItem("Gulab Jamun", "https://static.toiimg.com/thumb/63799510.cms?imgsize=1091643&width=800&height=800", "₹120"),
                FoodItem("Paneer Butter Masala", "https://www.aline-made.com/wp-content/uploads/2024/12/Paneer-Butter-Masala-2-scaled.jpg", "₹280"),
                FoodItem("Chocolate Cake", "https://foodess.com/wp-content/uploads/2018/02/moist-chocolate-cake.jpg", "₹450"),
                FoodItem("Masala Dosa", "https://vismaifood.com/storage/app/uploads/public/8b4/19e/427/thumb__1200_0_0_0_auto.jpg", "₹110")
            ),
            description = "When a person is happy, they enjoy celebratory and flavorful foods. Slightly sweet or rich dishes enhance positive emotions.",
            keywords = listOf("happy", "excited", "good", "great", "celebrate", "joy")
        ),
        MoodData(
            moodName = "Sad / Low",
            foods = listOf(
                FoodItem("Hot Chocolate", "https://aveganvisit.com/wp-content/uploads/2025/01/Hot-Chocolate-with-Oat-Milk-2-ws.jpg", "₹150"),
                FoodItem("Khichdi", "https://www.indianveggiedelight.com/wp-content/uploads/2020/09/quinoa-khichdi-featured.jpg", "₹180"),
                FoodItem("Rajma Chawal", "https://www.kuchpakrahahai.in/wp-content/uploads/2023/05/Rajma-chawal.jpg", "₹220"),
                FoodItem("Vegetable Soup", "https://www.eatingwell.com/thmb/JLknT1eefZc1Ve7AQwWOjmZ-4gg=/1500x0/filters:no_upscale():max_bytes(150000):strip_icc()/clean-fridge-soup-2000-1b9ab578ce04474fb8864266fe70098d.jpg", "₹140")
            ),
            description = "Comfort food helps release serotonin. Warm and home-style meals provide emotional comfort.",
            keywords = listOf("sad", "low", "unhappy", "cry", "lonely", "bad", "blue")
        ),
        MoodData(
            moodName = "Angry / Frustrated",
            foods = listOf(
                FoodItem("Mint Lemonade", "https://www.sharmispassions.com/wp-content/uploads/2025/04/lemon-mint-juice11.jpg", "₹90"),
                FoodItem("Curd Rice", "https://www.yellowthyme.com/wp-content/uploads/2019/04/South-indian-curd-rice-08751.jpg", "₹150"),
                FoodItem("Coconut Water", "https://kitchenofyouth.com/wp-content/uploads/2018/06/coconut-and-water-pic.jpg", "₹60"),
                FoodItem("Fresh Fruit Salad", "https://joyfoodsunshine.com/wp-content/uploads/2022/05/summer-fruit-salad-recipe-1.jpg", "₹180")
            ),
            description = "Cooling and hydrating foods calm the nervous system and reduce stress.",
            keywords = listOf("angry", "frustrated", "mad", "annoyed", "furious", "hate")
        ),
        MoodData(
            moodName = "Stressed / Anxious",
            foods = listOf(
                FoodItem("Dark Chocolate", "https://jindalcocoa.com/cdn/shop/files/DarkChocolateClassic_d43f0e02-bb10-4276-a95e-f704f6c1a6f6.jpg?v=1742475843", "₹250"),
                FoodItem("Banana", "https://zamaorganics.com/cdn/shop/files/banana1000_x_1000_px_1.png?v=1752738968", "₹40"),
                FoodItem("Oats Porridge", "https://gracefoods.com/images/cropped-Oats.jpg", "₹160"),
                FoodItem("Green Tea", "https://goodricketea.in/cdn/shop/articles/hot-chinese-green-tea-with-mint-with-splash-pouring-from-kettle-into-cup-steam-rises-dark-background-selective-focus_1100x.jpg?v=1760604172", "₹120")
            ),
            description = "These foods reduce cortisol (stress hormone) and improve focus.",
            keywords = listOf("stressed", "anxious", "worry", "panic", "tense", "pressure")
        ),
        MoodData(
            moodName = "Tired / Low Energy",
            foods = listOf(
                FoodItem("Banana Smoothie", "https://cookathomemom.com/wp-content/uploads/2020/10/MangoBananaSmoothieFinished.jpg", "₹160"),
                FoodItem("Peanut Butter Sandwich", "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7e/Peanut_Butter_and_Jelly_Sandwich.jpg/800px-Peanut_Butter_and_Jelly_Sandwich.jpg", "₹120"),
                FoodItem("Boiled Eggs", "https://cdn2.simplysated.com/wp-content/uploads/2015/03/steamed-eggs-68-2-P3280068-2.jpg", "₹80"),
                FoodItem("Dry Fruits", "https://happilo.com/cdn/shop/articles/high-protein-dry-fruits_309d6cb2-f6ee-4f80-b6b5-cf399477be2f.jpg?v=1741588741&width=2048", "₹500")
            ),
            description = "High-protein and natural sugar foods give instant and sustained energy.",
            keywords = listOf("tired", "exhausted", "sleepy", "lazy", "week", "energy", "drained")
        ),
        MoodData(
            moodName = "Sick / Not Feeling Well",
            foods = listOf(
                FoodItem("Vegetable Soup", "https://www.eatingwell.com/thmb/JLknT1eefZc1Ve7AQwWOjmZ-4gg=/1500x0/filters:no_upscale():max_bytes(150000):strip_icc()/clean-fridge-soup-2000-1b9ab578ce04474fb8864266fe70098d.jpg", "₹140"),
                FoodItem("Khichdi", "https://www.indianveggiedelight.com/wp-content/uploads/2020/09/quinoa-khichdi-featured.jpg", "₹180"),
                FoodItem("Turmeric Milk", "https://www.vegrecipesofindia.com/wp-content/uploads/2021/04/turmeric-milk-2.jpg", "₹100"),
                FoodItem("Ginger Tea", "https://cdn.prod.website-files.com/622a6fe969eefa25142deced/689fa40926b5953550bbdc81_tea%20with%20ginger.png", "₹60")
            ),
            description = "Light and immunity-boosting foods help in faster recovery.",
            keywords = listOf("sick", "ill", "fever", "cold", "flu", "cough", "weak")
        ),
        MoodData(
            moodName = "Relaxed / Chill",
            foods = listOf(
                FoodItem("Pizza", "https://images.ctfassets.net/j8tkpy1gjhi5/5OvVmigx6VIUsyoKz1EHUs/b8173b7dcfbd6da341ce11bcebfa86ea/Salami-pizza-hero.jpg", "₹350"),
                FoodItem("Cold Coffee", "https://c.ndtvimg.com/2022-09/v2v6l7k_cold_625x300_02_September_22.jpg", "₹180"),
                FoodItem("Nachos", "https://www.emborg.com/app/uploads/2023/07/1200x900px_3_Step_Nachos_Snack.png", "₹220"),
                FoodItem("Pasta", "https://s.lightorangebean.com/media/20240914160809/Spicy-Penne-Pasta_-done.png", "₹250")
            ),
            description = "Chilling out means enjoying some treats and comfort snacks.",
            keywords = listOf("relaxed", "chill", "calm", "peaceful", "happy", "netflix")
        )
    )

    fun getMoodForText(text: String): MoodData? {
        val lowerText = text.lowercase()
        return moods.firstOrNull { mood ->
            mood.keywords.any { keyword -> lowerText.contains(keyword) }
        }
    }
}
