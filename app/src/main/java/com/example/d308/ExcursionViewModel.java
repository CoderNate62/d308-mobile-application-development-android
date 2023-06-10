package com.example.d308;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.d308.model.Excursion;
import com.example.d308.repository.ExcursionRepository;

import java.util.List;

public class ExcursionViewModel extends AndroidViewModel {
    private ExcursionRepository repository;
    private LiveData<List<Excursion>> allExcursions;

    public ExcursionViewModel(@NonNull Application application) {
        super(application);
        repository = new ExcursionRepository(application);
        allExcursions = repository.getAllExcursions();
    }

    public LiveData<List<Excursion>> getExcursionsForVacation(int vacationId) {
        return repository.getExcursionsForVacation(vacationId);
    }

    public LiveData<List<Excursion>> getAllExcursions() {
        return allExcursions;
    }

    public void insert(Excursion excursion) {
        Log.d("ExcursionViewModel", "Inserting excursion: " + excursion.toString());
        Log.d("Excursion Vacation ID", "ID: " + excursion.getVacationId());
        repository.insert(excursion);
    }

    public void update(Excursion excursion) {
        repository.update(excursion);
    }

    public void delete(Excursion excursion) {
        repository.delete(excursion);
    }

    public void deleteExcursion(Excursion excursion) {
        repository.deleteExcursion(excursion);
    }

    public LiveData<Excursion> getExcursion(int id) {
        return repository.getExcursion(id);
    }
}
