package com.sleekapp.sleek.data

import com.sleekapp.sleek.model.NaturePhoto

object NatureRepository {
    val photos = listOf(
        NaturePhoto(
            id = "1",
            title = "Majestic Alpine Peaks",
            location = "Dolomites, Italy",
            photographer = "Simon Berger",
            imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1920&q=80",
            category = "Mountains",
            description = "Rugged limestone peaks rising dramatically above the emerald alpine meadows under a crisp blue sky."
        ),
        NaturePhoto(
            id = "2",
            title = "Enchanted Redwood Forest",
            location = "California, United States",
            photographer = "Dan Meyers",
            imageUrl = "https://images.unsplash.com/photo-1542273917363-3b1817f69a2d?auto=format&fit=crop&w=1920&q=80",
            category = "Forests",
            description = "Sunlight piercing through the ancient, towering canopy of ancient coastal redwoods, creating a mystical atmosphere."
        ),
        NaturePhoto(
            id = "3",
            title = "Thunderous Waterfall",
            location = "Iceland",
            photographer = "Kalen Emsley",
            imageUrl = "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1920&q=80",
            category = "Water",
            description = "A powerful cascade plunging into a crystal-clear turquoise basin surrounded by lush volcanic moss."
        ),
        NaturePhoto(
            id = "4",
            title = "Golden Hour Coastal Waves",
            location = "Big Sur, California",
            photographer = "Sean Oulashin",
            imageUrl = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1920&q=80",
            category = "Water",
            description = "Gentle waves crashing onto a pristine golden sand beach as the setting sun paints the sky in pastel hues."
        ),
        NaturePhoto(
            id = "5",
            title = "Aurora Borealis Night",
            location = "Tromsø, Norway",
            photographer = "Vincentiu Solomon",
            imageUrl = "https://images.unsplash.com/photo-1531366936337-7c912a4589a7?auto=format&fit=crop&w=1920&q=80",
            category = "Night Sky",
            description = "Vibrant emerald northern lights dancing across a starry arctic night sky mirrored in a tranquil fjord."
        ),
        NaturePhoto(
            id = "6",
            title = "Serene Mirror Lake",
            location = "Banff National Park, Canada",
            photographer = "Jeronimo Revilla",
            imageUrl = "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=1920&q=80",
            category = "Mountains",
            description = "Flawless glass-like reflection of snow-capped peaks and evergreen pines on the surface of an alpine lake."
        ),
        NaturePhoto(
            id = "7",
            title = "Vibrant Autumn Valley",
            location = "Vermont, United States",
            photographer = "Bailey Zindel",
            imageUrl = "https://images.unsplash.com/photo-1507783590521-92f44e27f6cf?auto=format&fit=crop&w=1920&q=80",
            category = "Forests",
            description = "A breathtaking panorama of rolling hills ablaze with fiery orange, crimson, and golden autumn foliage."
        ),
        NaturePhoto(
            id = "8",
            title = "Desert Sand Dunes at Sunset",
            location = "Sahara Desert",
            photographer = "Yasin Hasan",
            imageUrl = "https://images.unsplash.com/photo-1509316975850-ff9c5deb0cd9?auto=format&fit=crop&w=1920&q=80",
            category = "Sunsets",
            description = "Graceful wind-swept sand dunes casting deep purple shadows under a dramatic fiery orange sunset."
        ),
        NaturePhoto(
            id = "9",
            title = "Misty Bamboo Grove",
            location = "Kyoto, Japan",
            photographer = "Magdalena Kula Manchee",
            imageUrl = "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?auto=format&fit=crop&w=1920&q=80",
            category = "Forests",
            description = "Towering green bamboo stalks reaching toward the morning fog in a peaceful oriental sanctuary."
        ),
        NaturePhoto(
            id = "10",
            title = "Starry Milky Way Galaxy",
            location = "Atacama Desert, Chile",
            photographer = "Blese Mathew",
            imageUrl = "https://images.unsplash.com/photo-1506703719100-a0f3a48c0f86?auto=format&fit=crop&w=1920&q=80",
            category = "Night Sky",
            description = "The magnificent arch of the Milky Way galaxy glowing brilliantly above a rugged mountainous horizon."
        ),
        NaturePhoto(
            id = "11",
            title = "Tropical Paradise Lagoon",
            location = "Bora Bora, French Polynesia",
            photographer = "Christoph Schulz",
            imageUrl = "https://images.unsplash.com/photo-1512100356356-de1b84283e18?auto=format&fit=crop&w=1920&q=80",
            category = "Water",
            description = "Crystal clear sapphire and cyan waters gently lapping against powdery white coral sand."
        ),
        NaturePhoto(
            id = "12",
            title = "Winter Snow Wonderland",
            location = "Swiss Alps",
            photographer = "Sven Scheuermeier",
            imageUrl = "https://images.unsplash.com/photo-1517760444937-f6397edcbbcd?auto=format&fit=crop&w=1920&q=80",
            category = "Mountains",
            description = "Pristine white snow blankets covering pine trees and majestic jagged peaks under a soft winter sun."
        )
    )
}
