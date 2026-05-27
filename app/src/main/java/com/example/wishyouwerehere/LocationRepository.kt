package com.example.wishyouwerehere

/**
 * Provides the list of locations used by the app.
 * Data is kept in memory only - nothing is read from or written to disk.
 */
object LocationRepository {

    fun getSampleLocations(): List<Location> = listOf(
        Location(
            name        = "Melbourne CBD",
            city        = "Melbourne, VIC, Australia",
            lastVisit   = "15 Sep 2024",
            rating      = 4.5f,
            imageResId  = R.drawable.img_melbourne_cbd,
            description = "The Melbourne Central Business District is the vibrant heart of " +
                          "Victoria, lined with laneways full of street art, world-class " +
                          "restaurants, and iconic architecture including Flinders Street Station."
        ),
        Location(
            name        = "Great Ocean Road",
            city        = "Lorne, VIC, Australia",
            lastVisit   = "20 Jan 2024",
            rating      = 5.0f,
            imageResId  = R.drawable.img_great_ocean_road,
            description = "One of the world's most scenic coastal drives, the Great Ocean Road " +
                          "hugs the rugged Victorian coastline, passing through rainforest, " +
                          "surf towns, and culminating at the famous Twelve Apostles."
        ),
        Location(
            name        = "St Kilda Beach",
            city        = "St Kilda, VIC, Australia",
            lastVisit   = "25 Dec 2023",
            rating      = 4.0f,
            imageResId  = R.drawable.img_st_kilda,
            description = "St Kilda is Melbourne's beloved beachside suburb, famous for its " +
                          "historic Luna Park, the Esplanade market, vibrant café culture, " +
                          "and a resident colony of little penguins at the pier breakwater."
        ),
        Location(
            name        = "Dandenong Ranges",
            city        = "Belgrave, VIC, Australia",
            lastVisit   = "10 Jun 2024",
            rating      = 4.5f,
            imageResId  = R.drawable.img_dandenong_ranges,
            description = "A tranquil escape just 40 km from Melbourne, the Dandenong Ranges " +
                          "offer towering mountain ash forests, fern gullies, the famous " +
                          "Puffing Billy steam railway, and charming villages like Olinda."
        )
    )
}
