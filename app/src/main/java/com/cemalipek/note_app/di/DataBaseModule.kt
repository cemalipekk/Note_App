package com.cemalipek.note_app.di

import android.content.Context
import androidx.room.Room
import com.cemalipek.note_app.data.local.AppDatabase
import com.cemalipek.note_app.data.local.NoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Provides
    @Singleton
    fun provideDataBase(@ApplicationContext context: Context) : AppDatabase {
        return Room.databaseBuilder(
            context = context,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }


    @Provides
    fun provideNoteDao(db : AppDatabase) : NoteDao = db.noteDao()

}