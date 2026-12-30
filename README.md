# Suitmedia Assigment

An Android Native application developed as part of a Mobile Developer Internship Technical Assignment.

## Tech Stack

- **Language:** Kotlin
- **UI:** XML Views
- **Architecture:** Activity-based implementation
- **Networking:** Retrofit
- **JSON Parsing:** Gson
- **Asynchronous Processing:** Kotlin Coroutines
- **List:** RecyclerView
- **Image Loading:** Glide
- **Refresh:** SwipeRefreshLayout

## Features

- Palindrome checker with input validation.
- Welcome screen with dynamic user name.
- User list retrieved from Reqres API.
- User selection and data passing between Activities.
- Pull-to-refresh functionality.
- Pagination with infinite scrolling.
- Loading, empty, and error states.

## Project Structure

```text
app/
├── src/main/
│   ├── java/com/example/suitassigment/
│   │   ├── adapter/
│   │   ├── model/
│   │   ├── network/
│   │   ├── MainActivity.kt
│   │   ├── WelcomeActivity.kt
│   │   └── UserListActivity.kt
│   └── res/
│       └── layout/
├── build.gradle.kts
└── README.md
```

## Setup Instructions

1. Clone this repository.
2. Open the project in Android Studio.
3. Create a `local.properties` file in the project root.
4. Add your Reqres API key:

```properties
REQRES_API_KEY=YOUR_PUBLIC_API_KEY
```

5. Sync Gradle.
6. Run the application using an Android device or emulator.

## API

User data is retrieved from [Reqres](https://reqres.in/).

Endpoint:

`GET https://reqres.in/api/users?page=1&per_page=10`

Required header:

`x-api-key: YOUR_API_KEY`
