package com.enterprise.appphotos.presentation.dependencyinjection

import android.content.Context
import com.enterprise.appphotos.data.localdatasource.database.PhotoDatabase
import com.enterprise.appphotos.data.remotedatasource.retrofit.interfaces.TypicodeApi
import com.enterprise.appphotos.data.remotedatasource.retrofit.typicode.RetrofitTypicode
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class AppModule {


    @Singleton
    @Provides
    fun providePhotoDatabase(@ApplicationContext context: Context): PhotoDatabase {
        return PhotoDatabase.getDatabase(context)
    }


    @Provides
    @Singleton
    fun provideTypicodeApi(@ApplicationContext context: Context): TypicodeApi {
        return RetrofitTypicode.getRetrofitTypicodeApi(context)
    }


}