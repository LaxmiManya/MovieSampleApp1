package com.example.moviesampleapp.di

import android.content.Context
import androidx.room.Room
import com.example.moviesampleapp.data.local.AppDatabase
import com.example.moviesampleapp.data.local.MovieDao
import com.example.moviesampleapp.data.remote.MovieApi
import com.example.moviesampleapp.data.repository.MovieRepository
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

private const val BASE_URL =
    "https://68cc08ab716562cf507620db.mockapi.io/"

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule{
    @Provides
    fun provideBaseUrl() = BASE_URL

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(gson: Gson, client: OkHttpClient, baseUrl: String): Retrofit =
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()

    @Provides
    @Singleton
    fun provideMovieApi(retrofit: Retrofit): MovieApi =
        retrofit.create(MovieApi::class.java)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context):
            AppDatabase =
        Room.databaseBuilder(context,AppDatabase::class.java,"movies.db").build()

    @Provides
    @Singleton
    fun provideMovieDao(db: AppDatabase): MovieDao =
        db.movieDao()

    @Provides
    @Singleton
    fun provideRepository(api: MovieApi, dao: MovieDao): MovieRepository =
        MovieRepository(api,dao)

}