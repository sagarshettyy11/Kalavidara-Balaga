# Kalavidara Balaga — Folk Artist Employment Platform

**Project Title: 50 | MindMatrix VTU Internship Program**

A professional Android app built with **Kotlin + Jetpack Compose + Room DB** that connects Karnataka's folk artists with event managers.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material Design 3 |
| Database | Room DB (SQLite) |
| Architecture | MVVM + Repository Pattern |
| Navigation | Jetpack Navigation Compose |
| Async | Kotlin Coroutines + Flow |
| Images | Coil |
| Min SDK | 26 (Android 8.0) |
| Target SDK | 35 (Android 15) |

---

## App Features

### Dual Role System
- **Artist / Troupe**: Register, build profile, receive bookings
- **Event Manager**: Search artists, view profiles, send booking inquiries

### Screens
1. **Splash Screen** — Animated branding with Kannada text
2. **Onboarding** — 3-page walkthrough with swipe navigation
3. **Role Selection** — Choose Artist or Event Manager role
4. **Home Dashboard** — Featured artists, statistics, art form filter
5. **Search Screen** — Filter by district, art form, budget with real-time results
6. **Artist Detail** — Full profile with bio, instruments, pricing, portfolio gallery
7. **Booking Inquiry** — Event manager submits booking form
8. **Profile Builder** — Step-by-step troupe profile creation
9. **My Bookings** — Manage and confirm/decline booking inquiries

### Room DB Entities
- **Artist** — Full troupe profile with all performance details
- **BookingInquiry** — Booking requests with status tracking

---

## Project Structure

```
app/src/main/java/com/kalavidarabalaga/
├── KalavidaraApp.kt           # Application class
├── MainActivity.kt            # Entry point
├── data/
│   ├── db/
│   │   ├── AppDatabase.kt     # Room database + sample data seeding
│   │   ├── entities/
│   │   │   ├── Artist.kt      # Artist entity
│   │   │   └── BookingInquiry.kt
│   │   └── dao/
│   │       ├── ArtistDao.kt   # CRUD + search queries
│   │       └── BookingDao.kt
│   └── repository/
│       ├── ArtistRepository.kt
│       └── BookingRepository.kt
├── ui/
│   ├── theme/
│   │   ├── Color.kt           # Saffron / Maroon / Teal palette
│   │   ├── Theme.kt           # Material3 light theme
│   │   └── Type.kt            # Typography scale
│   ├── screens/
│   │   ├── SplashScreen.kt
│   │   ├── OnboardingScreen.kt
│   │   ├── RoleSelectionScreen.kt
│   │   ├── HomeScreen.kt
│   │   ├── SearchScreen.kt
│   │   ├── ArtistDetailScreen.kt
│   │   ├── BookingScreen.kt
│   │   ├── ProfileBuilderScreen.kt
│   │   └── MyBookingsScreen.kt
│   └── viewmodel/
│       ├── ArtistViewModel.kt
│       └── BookingViewModel.kt
└── navigation/
    ├── Screen.kt              # Sealed class route definitions
    └── AppNavigation.kt       # NavHost setup
```

---

## How to Open in Android Studio

1. Open **Android Studio** (Electric Eel or newer)
2. Click **"Open"** and select the `KalavidaraBalaga` folder
3. Let Gradle sync complete
4. Run on an emulator or physical device (Android 8.0+)

---

## Sample Data

The app auto-seeds **6 sample folk artist troupes** on first launch:
- Chennamma Dollu Sangha (Dollu Kunitha) — Bengaluru Rural
- Mysuru Yaksha Mandali (Yakshagana) — Mysuru
- Veerabhadra Gorava Kunitha (Gorava Kunitha) — Davangere
- Shakthi Pooja Kunitha (Pooja Kunitha) — Tumkur
- Kambala Veeragase Sangha (Veeragase) — Hassan
- Karavali Lambani Nritya (Lambani Folk Dance) — Bellary

---

## Color Palette

| Color | Hex | Usage |
|-------|-----|-------|
| Deep Saffron | #E65100 | Primary dark |
| Saffron | #FF6D00 | Primary brand |
| Golden Yellow | #FFC107 | Ratings, accents |
| Deep Maroon | #7B1FA2 | Secondary role |
| Teal Green | #00695C | Pricing, verified |

---

*Built for MindMatrix VTU Internship Program — Project Title: 50*
