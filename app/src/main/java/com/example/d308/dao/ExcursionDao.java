package com.example.d308.dao;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.d308.model.Excursion;

import java.util.List;

@Dao
public interface ExcursionDao {

    @Query("SELECT * FROM excursion")
    LiveData<List<Excursion>> getAll();

    @Delete
    void deleteExcursion(Excursion excursion);

    @Query("SELECT * FROM excursion WHERE vacationId = :vacationId")
    LiveData<List<Excursion>> getExcursionsForVacation(int vacationId);

    @Query("SELECT * FROM excursion WHERE id = :id")
    LiveData<Excursion> getExcursion(int id);

    @Insert
    void insert(Excursion excursion);

    @Update
    void update(Excursion excursion);

    @Delete
    void delete(Excursion excursion);

    @Query("SELECT COUNT(*) FROM excursion WHERE vacationId = :vacationId")
    int countExcursionsForVacation(int vacationId);
}