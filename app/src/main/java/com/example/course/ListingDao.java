package com.example.course;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ListingDao {
    @Insert
    void insert(Listing listing);

    @Update
    void update(Listing listing);

    @Delete
    void delete(Listing listing);

    @Query("SELECT * FROM listings WHERE userId = :userId ORDER BY id DESC")
    List<Listing> getListingsForUser(String userId);

    @Query("SELECT * FROM listings WHERE id = :id")
    Listing getListingById(int id);
}