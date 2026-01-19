package su.aks.lamp.common

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import su.aks.lamp.db.LampDatabaseHolder
import su.aks.lamp.db.LampDatabaseHolderImpl
import javax.inject.Singleton

@Suppress("UNUSED")
@Module
@InstallIn(SingletonComponent::class)
object CommonModule {

    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext appContext: Context,
    ): LampDatabaseHolder = LampDatabaseHolderImpl(appContext)

}