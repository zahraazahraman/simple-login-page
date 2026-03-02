# LoginPage Android App

A feature-rich Android application demonstrating a login and signup flow with local data persistence, theme customization, and multi-language support.

## 🚀 Features

- **User Authentication**:
  - **Login**: Validate users against locally stored credentials or a static resource list.
  - **Signup**: Register new users and store their credentials securely using `SharedPreferences`.
- **Theme Toggling**: Seamlessly switch between Light and Dark modes.
- **Localization**: Supports English and Arabic languages with persistent settings.
- **Background Music**: Integrated `MusicManager` to control background audio across different activities.
- **Input Validation**: Real-time validation for login and signup forms using `TextInputLayout`.
- **Dynamic UI**: Personalized welcome messages and date displays upon successful login.

## 🛠 Technologies Used

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack/Android View System](https://developer.android.com/jetpack)
- **Material Design**: [Material Components for Android](https://material.io/develop/android)
- **Data Persistence**: `SharedPreferences`
- **Audio**: `MediaPlayer` for background music.
- **Build System**: Gradle (Kotlin DSL)

## 📦 Project Structure

- `MainActivity`: Handles user login and provides entry points for signup and settings (music, theme, language).
- `SignupActivity`: Allows new users to create an account.
- `SecondActivity`: The main dashboard shown after a successful login.
- `MusicManager`: A singleton object managing the background music state.

## ⚙️ Setup & Installation

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/zahraazahraman/LoginPage.git
    ```
2.  **Open in Android Studio**:
    - Select `File > Open` and navigate to the project folder.
3.  **Sync Gradle**:
    - Ensure you have the latest Android SDK and Gradle versions installed.
4.  **Run the App**:
    - Connect an Android device or start an emulator and click the **Run** button.

## 📖 Usage

1.  **Signup**: On the login screen, click the "Sign up" link to create a new account.
2.  **Login**: Enter your registered username and password.
3.  **Settings**: Use the icons in the header to:
    - 🎵 Toggle background music.
    - 🌙 Switch between Dark and Light themes.
    - 🌐 Change the app language (English/Arabic).

---
*Developed for educational purposes.*
