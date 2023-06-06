package com.example.d308;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.d308.model.Vacation;
import com.example.d308.repository.VacationRepository;

import java.util.List;

public class VacationViewModel extends AndroidViewModel {

    private VacationRepository repository;

    private LiveData<List<Vacation>> allVacations;

    public VacationViewModel(Application application) {
        super(application);
        repository = new VacationRepository(application);
        allVacations = repository.getAllVacations();
    }

    LiveData<List<Vacation>> getAllVacations() {
        return allVacations;
    }

    public void insert(Vacation vacation) {
        repository.insert(vacation);
    }
}