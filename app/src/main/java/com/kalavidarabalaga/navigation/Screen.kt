package com.kalavidarabalaga.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object RoleSelection : Screen("role_selection")
    object Home : Screen("home")
    object Search : Screen("search")
    object ArtistDetail : Screen("artist_detail/{artistId}") {
        fun createRoute(artistId: Long) = "artist_detail/$artistId"
    }
    object Booking : Screen("booking/{artistId}/{artistName}") {
        fun createRoute(artistId: Long, artistName: String) = "booking/$artistId/$artistName"
    }
    object ProfileBuilder : Screen("profile_builder")
    object MyBookings : Screen("my_bookings")
}
