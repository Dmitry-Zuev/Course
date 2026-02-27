package com.example.course;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(entities = {Listing.class}, version = 2) // версия увеличена до 2
public abstract class AppDatabase extends RoomDatabase {
    public abstract ListingDao listingDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "rental_database")
                            .fallbackToDestructiveMigration() // при изменении схемы данные будут удалены
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}