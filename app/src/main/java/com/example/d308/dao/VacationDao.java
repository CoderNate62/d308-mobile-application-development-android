package com.example.d308.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.d308.model.Vacation;

import java.util.List;

@Dao
public interface VacationDao {

    @Query("SELECT * FROM vacation_table")
    LiveData<List<Vacation>> getAll();

    @Query("SELECT * FROM vacation_table WHERE id = :id")
    LiveData<Vacation> getById(int id);

    @Insert
    void insert(Vacation vacation);

    @Delete
    void delete(Vacation vacation);

    @Update
    void update(Vacation vacation);
}
