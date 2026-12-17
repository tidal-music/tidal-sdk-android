package com.tidal.sdk.eventproducer.di

import android.content.Context
import androidx.room.Room
import com.tidal.sdk.eventproducer.database.EventsDatabase
import com.tidal.sdk.eventproducer.database.EventsDatabase.Companion.EVENTS_DATABASE_NAME
import com.tidal.sdk.eventproducer.events.EventsLocalDataSource
import com.tidal.sdk.eventproducer.model.EventsConfigProvider
import com.tidal.sdk.eventproducer.monitoring.MonitoringLocalDataSource
import com.tidal.sdk.eventproducer.utils.DatabaseSizeChecker
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@BindingContainer
internal class DatabaseModule {

    @Provides
    @SingleIn(AppScope::class)
    fun provideEventsDatabase(context: Context): EventsDatabase =
        Room.databaseBuilder(context, EventsDatabase::class.java, EVENTS_DATABASE_NAME).build()

    @Provides
    @SingleIn(AppScope::class)
    fun provideEventLocalDataSource(db: EventsDatabase): EventsLocalDataSource = db.eventDao()

    @Provides
    @SingleIn(AppScope::class)
    fun provideMonitoringDataSource(db: EventsDatabase): MonitoringLocalDataSource {
        return db.monitoringDao()
    }

    @Provides
    @SingleIn(AppScope::class)
    fun provideDatabaseSizeChecker(
        db: EventsDatabase,
        configProvider: EventsConfigProvider,
    ): DatabaseSizeChecker = DatabaseSizeChecker(db, configProvider.config.maxDiskUsageBytes)
}
