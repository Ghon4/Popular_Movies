package com.example.android.popularmovies;


public class Configuration {

    public static String Movie_Trailer = "http://api.themoviedb.org/3/movie/";
    public static String Movie_Review = "http://api.themoviedb.org/3/movie/";
    public static String Review_PATH = "/reviews?api_key=" + BuildConfig.TMDB_API_KEY;
    public static String TRAILER_PATH = "/videos?api_key=" + BuildConfig.TMDB_API_KEY;
    public static String YOUTUBE_APIKEY = BuildConfig.YOUTUBE_API_KEY;


}
