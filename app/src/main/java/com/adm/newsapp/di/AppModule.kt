package com.adm.newsapp.di

import android.app.Application
import com.adm.newsapp.data.manager.LocalUserManagerImpl
import com.adm.newsapp.domain.manager.LocalUserManager
import com.adm.newsapp.domain.usecases.AppEntryUseCases
import com.adm.newsapp.domain.usecases.ReadAppEntry
import com.adm.newsapp.domain.usecases.SaveAppEntry
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalUserManger(
        application: Application
    ): LocalUserManager = LocalUserManagerImpl(context = application)

    @Provides
    @Singleton
    fun provideAppEntryUseCases(
        localUserManger: LocalUserManager
    ): AppEntryUseCases = AppEntryUseCases(
        readAppEntry = ReadAppEntry(localUserManger),
        saveAppEntry = SaveAppEntry(localUserManger)
    )

}