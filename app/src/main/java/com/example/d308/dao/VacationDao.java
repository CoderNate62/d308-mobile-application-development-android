package com.example.d308.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.d308.model.Vacation;

import java.util.Date;
import java.util.List;

@Dao
public interface VacationDao {

    @Query("SELECT * FROM vacation_table")
    LiveData<List<Vacation>> getAll();

    @Query("SELECT * FROM vacation_table WHERE id = :id")
    LiveData<Vacation> getById(int id);

    @Query("SELECT * FROM vacation_table WHERE startDate >= :date ORDER BY startDate LIMIT 1")
    LiveData<Vacation> getNextVacation(Date date);

    @Query("UPDATE vacation_table SET startDate = :date WHERE id = :vacationId")
    void updateStartDate(int vacationId, Date date);

    @Query("UPDATE vacation_table SET endDate = :date WHERE id = :vacationId")
    void updateEndDate(int vacationId, Date date);

    @Insert
    void insert(Vacation vacation);

    @Delete
    void delete(Vacation vacation);

    @Update
    void update(Vacation vacation);
}
