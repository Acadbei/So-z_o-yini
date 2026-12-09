# So‘z Topish (Hangman) — O‘zbekcha Android O‘yini

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Kotlin-2.4-7F52FF?logo=kotlin&logoColor=white)
![UI](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Database](https://img.shields.io/badge/Storage-Room%20Offline-0F5C6E)

O‘zbek tilida (lotin alifbosida) ishlab chiqilgan zamonaviy, to‘liq oflayn **“So‘z Topish (Hangman)”** mobil o‘yini. Ilova **Kotlin** va **Jetpack Compose (Material Design 3)** texnologiyalari asosida yaratilgan bo‘lib, barcha ma’lumotlar va o‘yin statistikasi qurilmaning lokal xotirasida saqlanadi.

---

## Asosiy imkoniyatlar

- **5 ta mavzuli kategoriya (84 ta so‘z):**
  - **Hayvonlar** (18 ta so‘z)
  - **Mevalar** (18 ta so‘z)
  - **Kasblar** (18 ta so‘z)
  - **Shaharlar** (15 ta so‘z)
  - **Tabiat** (15 ta so‘z)
- **O‘zbek lotin alifbosiga mos klaviatura:** `O‘`, `G‘`, `Sh`, `Ch` maxsus harflari alohida qatorga ajratilgan va so‘zlarda yaxlit harf sifatida tokenizatsiya qilinadi (masalan: `O‘-Q-I-T-U-V-CH-I`, `Q-A-L-D-I-R-G‘-O-CH`).
- **Bosqichma-bosqich chiziluvchi Hangman tasviri:** Har bir noto‘g‘ri urinishda (jami 6 ta imkoniyat) bosh, tana, qo‘llar va oyoqlar `Canvas` orqali silliq animatsiya bilan chiziladi.
- **Maslahat (Hint) tizimi:** Har bir so‘z uchun o‘zbekcha qisqa izoh mavjud.
- **G‘alaba va Mag‘lubiyat ekranlari:** G‘alaba holatida konfetti animatsiyasi, ballar va seriya (streak) ko‘rsatiladi; mag‘lubiyatda esa yashirin so‘z ochib beriladi.
- **Lokal statistika va tarix:** Jami o‘yinlar, g‘alabalar, mag‘lubiyatlar, g‘alaba foizi, joriy va eng uzun seriya, umumiy ball, kategoriyalar kesimidagi progress hamda so‘nggi o‘yinlar tarixi **Room (SQLite)** bazasida saqlanadi.
- **Yorug‘ va Tungi rejim (Light / Dark Theme):** Moslashuvchan Material 3 dizayn, planshetlar uchun `NavigationRail` va telefonlar uchun `NavigationBar`.
- **100% Oflayn:** Internet aloqasisiz to‘liq ishlaydi.

---

## Texnologik stek

| Qatlam | Texnologiya |
|---|---|
| Til | Kotlin |
| UI | Jetpack Compose, Material Design 3 |
| Arxitektura | MVVM + Repository Pattern |
| Navigatsiya | Navigation Compose |
| Lokal baza | Room Database (SQLite) + KSP |
| Asinxronlik | Kotlin Coroutines & StateFlow / Flow |
| Tipografiya | Outfit & Plus Jakarta Sans (lokal `.ttf`) |
| Testlar | JUnit 4 |

---

## Loyiha tuzilishi

```text
app/src/main/java/com/example/
├── MainActivity.kt                  # Asosiy Activity va Navigation Compose grafigi
├── data/
│   ├── local/
│   │   ├── AppDatabase.kt           # Room ma'lumotlar bazasi
│   │   ├── GameResultDao.kt         # SQLite DAO so'rovlari
│   │   └── GameResultEntity.kt      # O'yin natijalari jadvali
│   ├── model/
│   │   ├── UzbekAlphabet.kt         # 28 harfli klaviatura va O‘, G‘, Sh, Ch tokenizatori
│   │   └── WordBank.kt              # 5 ta kategoriya va 84 ta o'zbekcha so'z bazasi
│   └── repository/
│       └── GameStatsRepository.kt   # Reaktiv statistika agregatsiyasi
└── ui/
    ├── components/
    │   ├── HangmanCanvas.kt         # 6 bosqichli animatsiyali rasm va konfetti
    │   └── UzbekKeyboard.kt         # O‘zbekcha maxsus klaviatura komponenti
    ├── game/
    │   ├── GameScreen.kt            # O‘yin ekrani va g‘alaba/mag‘lubiyat oynalari
    │   └── HangmanViewModel.kt      # O‘yin holati, ball hisoblash va logika
    ├── home/
    │   └── HomeScreen.kt            # Bosh sahifa, tezkor o‘yin va kategoriyalar
    ├── stats/
    │   └── StatsScreen.kt           # Statistika va o‘yinlar tarixi ekrani
    └── theme/                       # Color, Type va Material 3 Theme
```

---

## Ishga tushirish va APK yig‘ish

1. Loyihani Android Studio orqali oching yoki terminalda klonlang.
2. Debug APK yaratish uchun:
   ```bash
   ./gradlew assembleDebug
   ```
3. Birlik testlarini ishga tushirish uchun:
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```

---

## Muallif

**MUXAMETALIYEV MUHAMMADALI RAXMONOVIÇ**  
**Guruh:** `022-23 SKIo‘` talabasi tomonidan ishlab chiqildi.
