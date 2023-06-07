package com.example.d308.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.d308.util.Converters;

import java.util.Date;

@Entity(tableName = "vacation_table")
public class Vacation {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String hotel;
    private boolean alert;

    @TypeConverters(Converters.class)
    private Date startDate;

    @TypeConverters(Converters.class)
    private Date endDate;

    // Room expects at least one constructor, and if more than one, then
    // one of them must be without parameters.
    public Vacation(int id, String title, String hotel, Date startDate, Date endDate, boolean alert) {
        this.id = id;
        this.title = title;
        this.hotel = hotel;
        this.startDate = startDate;
        this.endDate = endDate;
        this.alert = alert;
    }

    // Empty constructor needed for Room
    public Vacation() {}

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getHotel() {
        return hotel;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public boolean getAlert() {
        return this.alert;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setHotel(String hotel) {
        this.hotel = hotel;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public void setAlert(boolean alert) {
        this.alert = alert;
    }
}

