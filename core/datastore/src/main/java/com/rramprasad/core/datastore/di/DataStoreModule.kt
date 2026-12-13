package com.rramprasad.core.datastore.di

import android.content.Context
import com.rramprasad.core.datastore.TokenDataStore
import com.rramprasad.core.security.CryptoManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    fun provideTokenDataStore(
        @ApplicationContext context: Context,
        cryptoManager: CryptoManager
    ): TokenDataStore {
        return TokenDataStore(context, cryptoManager)
    }
}
