# AuthApp: Premium Android Authentication with SQLite 🚀

A high-performance, visually stunning Android application built with **Java** and **SQLite** for secure local authentication.

## 📱 Features
- **Premium UI/UX:** Built with Google's Material Components, custom bold typography, and a modern design system.
- **Secure Authentication:** Complete Login and Sign-Up workflows with real-time field validation.
- **Local Persistence:** Uses SQLite for local data storage, including full CRUD operations:
    - `addUser(name, email, password)`
    - `checkUser(email, password)`
    - `updateName(email, newName)`
    - `updatePassword(email, newPassword)`
    - `deleteAccount(email)`
- **Dynamic Dashboard:** Personalized welcome screens with membership cards and security insight widgets.
- **Responsive Layouts:** Designed using `ConstraintLayout` to adapt to various screen sizes.

## 🛠️ Technical Stack
- **Languages:** Java 8+
- **Database:** SQLite (local persistence)
- **UI Framework:** Android Material Components
- **Build System:** Gradle (enabled for AndroidX)

## 🏗️ Getting Started
1. Clone the repository:
   ```bash
   git clone https://github.com/LWEK009/khlifi-app-java-auth-sqlite.git
   ```
2. Open the project in **Android Studio**.
3. Let Gradle sync and download dependencies.
4. Run the app on your preferred emulator (e.g., Pixel 9) or physical device.

## 📸 Presentation
This application is designed to demonstrate high-level Android development practices, emphasizing clean architecture between UI activities and the database layer.
