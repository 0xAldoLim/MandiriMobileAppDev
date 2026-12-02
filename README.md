# Mandiri News

Mandiri News is an Android news reader I built as the final project of the Bank Mandiri x Rakamin Academy project-based internship for mobile app developers. It presents business headlines and a continuously paginated finance/technology news feed using NewsAPI, with an interface inspired by Mandiri's navy and yellow color direction and an original “MN” mark.

## Features

- Business headlines from `/v2/top-headlines` in a horizontal list
- All-news feed from `/v2/everything` with guarded infinite scrolling
- URL-based article deduplication and end-of-results detection
- Pull-to-refresh for both feeds
- Friendly loading, empty, missing-key, network, and retry states
- Article detail screen with browser handoff
- Safe image and date fallbacks

## Tech stack and architecture

The app uses Kotlin, XML layouts, ViewBinding, Material Components, RecyclerView, Retrofit/Gson, OkHttp logging, Coroutines, StateFlow, Glide, and JUnit. It follows MVVM: Retrofit DTOs are mapped into domain models, a repository owns network error conversion, `MainViewModel` owns loading/pagination state, and activities render immutable `NewsUiState` values.

```text
app/src/main/java/dev/rakamin/newsapp/
├── data/{model,remote,repository}
├── domain/{model,mapper}
├── ui/{common,detail,main}
└── utils
```

## Setup

1. Clone this repository.
2. Open the project in Android Studio.
3. Copy `local.properties.example` to `local.properties`.
4. Add your key: `NEWS_API_KEY=your_real_newsapi_key`.
5. Sync Gradle.
6. Select an Android 6.0+ device or emulator and run the `app` configuration.

`local.properties` is ignored by Git. The Gradle build exposes its value as `BuildConfig.NEWS_API_KEY`; no key is committed. Without a configured key, the app remains stable and displays “Please add NEWS_API_KEY in local.properties.”

## NewsAPI endpoints

- `GET https://newsapi.org/v2/top-headlines` (`country=us`, `category=business`)
- `GET https://newsapi.org/v2/everything` (finance/banking query, newest first, paginated)

News content is powered by [NewsAPI](https://newsapi.org/).

## Testing and building

```bash
./gradlew clean
./gradlew test
./gradlew assembleDebug
```

Unit tests cover date formatting fallbacks, null-safe DTO mapping, and pagination call/page guards.

## How it is built

- **MVVM:** activities contain rendering and navigation only; asynchronous behavior and state live in `MainViewModel`.
- **Retrofit:** the service models both required endpoints, while the repository maps transport models and converts failures into user-facing results.
- **Infinite scrolling:** a near-end listener requests the next page; `PaginationController` rejects overlapping requests, advances only after a full successful page, and stops on a short/empty page.
- **Error handling:** missing credentials, API/network errors, empty results, pagination failures, and unavailable browser links are handled without crashes.
- **UI:** navy establishes the product identity, yellow provides contrast, and rounded white cards create a clear hierarchy on the light background without using official logo assets.
