package com.example.saveapp.di

import android.app.Application
import androidx.room.Room
import com.example.saveapp.data.NoteDao
import com.example.saveapp.data.NoteDatabase
import com.example.saveapp.data.NoteRepository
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
    fun provideDatabase(app: Application): NoteDatabase = Room.databaseBuilder(
        app,
        NoteDatabase::class.java,
        "note_db"
    ).build()


    @Provides
    @Singleton
    fun provideDao(db: NoteDatabase): NoteDao=db.noteDao()

    @Provides
    @Singleton
    fun provideRepository(dao:NoteDao): NoteRepository= NoteRepository(dao)
}