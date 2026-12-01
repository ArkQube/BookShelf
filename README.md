# BookShelf

Offline Android app for tracking a library book inventory and lending status using **Kotlin**, **Jetpack Compose (Material 3)**, **Room SQLite**, **MVVM**, and **Type-Safe Navigation Compose**.

---

## Requirements on a New System
- **Android Studio** (Ladybug or newer recommended)
- **Android SDK Platform 35** (`compileSdk = 35`, `minSdk = 24`)
- **Internet connection** for the first Gradle Sync (to download dependencies)
- An **Android Emulator (AVD)** or physical Android device (USB Debugging enabled)

---

## How to Clone & Run on a New PC
1. **Clone the repository:**
   ```bash
   git clone https://github.com/ArkQube/BookShelf.git
   ```
2. **Open in Android Studio:**
   - Launch Android Studio → **File → Open...**
   - Select the **`BookShelf`** folder directly (the folder containing `build.gradle.kts` and `settings.gradle.kts`).
3. **Gradle Sync:**
   - Wait for Gradle Sync to finish.
   - Android Studio automatically creates `local.properties` with your PC's Android SDK path (`sdk.dir=...`). No code changes are needed.
4. **Run the App:**
   - Select an emulator/device and click **Run (`▶`)**.
   - Or build the debug APK from terminal:
     ```bash
     # Windows
     .\gradlew.bat assembleDebug

     # macOS / Linux
     ./gradlew assembleDebug
     ```
   - Generated APK path: `app/build/outputs/apk/debug/app-debug.apk`

---

## Package Structure (`com.example.bookshelf`)
- `data/` — `Book.kt` (`@Entity` `book_table`), `BookDao.kt` (`@Dao`), `LibraryDatabase.kt` (`@Database` Singleton)
- `viewmodel/` — `BookViewModel.kt` (`allBooks: StateFlow`, `addBook`, `updateBook`, `deleteBook`)
- `navigation/` — `NavRoutes.kt` (`Catalog`, `AddBook`, `BookDetail`), `NavGraph.kt` (`Scaffold` + `NavigationBar` + `NavHost`)
- `screens/` — `CatalogScreen.kt`, `AddBookScreen.kt`, `BookDetailScreen.kt`
- `MainActivity.kt` — App entry point

---

<details>
<summary>App Name / Project Rename Instructions (BookShelf → LibraryTracker)</summary>

### What to Replace

| File | Current Value | Replace With |
|---|---|---|
| `app/src/main/res/values/strings.xml` | `<string name="app_name">BookShelf</string>` | `<string name="app_name">LibraryTracker</string>` |
| `settings.gradle.kts` *(optional)* | `rootProject.name = "BookShelf"` | `rootProject.name = "LibraryTracker"` |
| `app/src/main/res/values/themes.xml` *(optional)* | `Theme.BookShelf` | `Theme.LibraryTracker` |
| `app/src/main/AndroidManifest.xml` *(optional)* | `android:theme="@style/Theme.BookShelf"` | `android:theme="@style/Theme.LibraryTracker"` |

### One-Shot Command (PowerShell — run inside `BookShelf` folder)
```powershell
(Get-Content app/src/main/res/values/strings.xml) -replace 'BookShelf', 'LibraryTracker' | Set-Content app/src/main/res/values/strings.xml
(Get-Content settings.gradle.kts) -replace 'BookShelf', 'LibraryTracker' | Set-Content settings.gradle.kts
(Get-Content app/src/main/res/values/themes.xml) -replace 'Theme.BookShelf', 'Theme.LibraryTracker' | Set-Content app/src/main/res/values/themes.xml
(Get-Content app/src/main/AndroidManifest.xml) -replace 'Theme.BookShelf', 'Theme.LibraryTracker' | Set-Content app/src/main/AndroidManifest.xml
.\gradlew.bat assembleDebug
```

### One-Shot Command (macOS / Linux — run inside `BookShelf` folder)
```bash
sed -i 's/BookShelf/LibraryTracker/g' app/src/main/res/values/strings.xml settings.gradle.kts app/src/main/res/values/themes.xml app/src/main/AndroidManifest.xml
./gradlew assembleDebug
```

After running the command, click **Sync Now** in Android Studio and **Run (`▶`)**.

</details>
