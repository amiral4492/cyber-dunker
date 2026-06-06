package com.cyberdunker.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath
import org.koin.dsl.module
import java.io.File

val desktopModule = module {
    single<DataStore<Preferences>> {
        val dir = System.getProperty("user.home") + "/.cyberdunker"
        File(dir).mkdirs()
        PreferenceDataStoreFactory.createWithPath {
            ("$dir/game_state.preferences_pb").toPath()
        }
    }
}
