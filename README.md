# 🚗 Car Deals App

A simple Android application that showcases a list of cars and their details. This project demonstrates basic Android development concepts using Java and standard UI components.

## ✨ Features

- **Car List:** Displays a list of cars (Alfa Romeo, Volkswagen, BMW, Mercedes) with their respective logos and names.
- **Car Details:** Tapping on a car from the list navigates to a details screen that shows comprehensive information, including the car's model, price, color, and a larger photo.
- **About Section:** Includes an "About" page accessible from the main screen.

## 🛠️ Technical Details

- **Language:** Java
- **Minimum SDK:** 24 (Android 7.0 Nougat)
- **Target SDK:** 34 (Android 14)
- **Key Components Used:**
  - `ListView` & custom `BaseAdapter` for displaying the list of cars.
  - `Intent` for navigating between `MainActivity`, `DetailActivity`, and `AboutActivity` and passing data.
  - XML Layouts for UI design (`myrow.xml` for custom list items).

## 📂 Project Structure

```text
car-deals-android-app/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/myapplication/
│   │   │   │   ├── AboutActivity.java   # Information page
│   │   │   │   ├── DetailActivity.java  # Car details page
│   │   │   │   └── MainActivity.java    # Main car list page
│   │   │   ├── res/
│   │   │   │   ├── drawable/            # Car images and icons
│   │   │   │   ├── layout/              # XML layouts (activity_main, myrow, etc.)
│   │   │   │   └── values/              # Strings, colors, and themes
│   │   │   └── AndroidManifest.xml      # App configuration
│   └── build.gradle.kts                 # App-level build config
├── gradle/                              # Gradle wrapper and versions
├── build.gradle.kts                     # Project-level build config
└── settings.gradle.kts                  # Project settings
```

### 🔑 Key Components Summary

- **`MainActivity.java`**: The main entry point that initializes the list of cars and handles navigation to detail screens.
- **`DetailActivity.java`**: Responsible for displaying the specific details (price, color, model) of the selected car.
- **`AboutActivity.java`**: A simple screen that contains information about the application or the developer.

## 🚀 Getting Started

To run this project locally:

1.  Clone the repository to your local machine.
2.  Open the project in **Android Studio**.
3.  Sync the project with Gradle files.
4.  Build and run the application on an emulator or a physical device.

---

_May your builds be fast and your cars be faster!_ ⚙️🏎️
