package com.example.d308.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.d308.model.Vacation;

import java.util.List;

@Dao
public interface VacationDao {
    @Query("SELECT * FROM vacation")
    List<Vacation> getAll();

    @Insert
    void insert(Vacation vacation);

    @Delete
    void delete(Vacation vacation);

    @Update
    void update(Vacation vacation);
}
