package com.miftah.movie.data.remote.api

import com.miftah.movie.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

/**
 * OkHttp interceptor that automatically appends the OMDB API key
 * to every request as the `apikey` query parameter.
 *
 * OMDB expects: https://www.omdbapi.com/?apikey=YOUR_KEY&...
 */
class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val url = original.url.newBuilder()
            .addQueryParameter("apikey", BuildConfig.OMDB_API_KEY)
            .build()
        val request = original.newBuilder().url(url).build()
        return chain.proceed(request)
    }
}
