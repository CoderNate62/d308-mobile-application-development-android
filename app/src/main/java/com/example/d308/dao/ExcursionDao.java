package com.example.d308.dao;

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
    List<Excursion> getAll();

    @Query("SELECT * FROM excursion WHERE vacation_id = :vacationId")
    List<Excursion> getExcursionsForVacation(int vacationId);

    @Insert
    void insert(Excursion excursion);

    @Update
    void update(Excursion excursion);

    @Delete
    void delete(Excursion excursion);
}
