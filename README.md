# Popular Movies App

## Quick start
Discover popular and highly rated movies on the web. It displays a scrolling grid of movie trailers, launches a details screen whenever a particular movie is selected, allows users to save favorites, play trailers, and read user reviews. 
This app utilizes core Android user interface components and fetches movie information using themoviedb.org web API
### Tools Required
- Java
- httpURLConnection
- Exoplayer
- Espresso
- Picasso
- ViewMode

## Build it

Two free keys are needed, and neither belongs in the source:

- a TMDB API key from <https://www.themoviedb.org/settings/api>, for the movie, review and trailer requests
- a YouTube Data API key from <https://console.cloud.google.com/apis/credentials>, for the trailer player

Put them in `local.properties` next to the SDK path. The file is already in `.gitignore`:

```properties
sdk.dir=/path/to/Android/sdk
TMDB_API_KEY=your-tmdb-key
YOUTUBE_API_KEY=your-youtube-key
```

The build reads both into `BuildConfig`, so the app builds and runs without any key in the repository. Then:

```bash
./gradlew installDebug
```

## About the old keys

Earlier versions of this repository had a TMDB key and a YouTube key written into `Configuration.java` and `NetworkUtils.java`. Any key in this repository's history has to be treated as public: generate your own as above rather than reusing one from the history.
