package com.example.d308;

import android.app.Application;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

import com.example.d308.model.Excursion;
import com.example.d308.model.Vacation;
import com.example.d308.repository.VacationRepository;

import java.util.Date;
import java.util.List;

public class VacationViewModel extends AndroidViewModel {

    private VacationRepository repository;
    private LiveData<List<Vacation>> allVacations;
    private LiveData<List<Excursion>> allExcursions;

    private MutableLiveData<Vacation> nextVacation = new MutableLiveData<>();  // Declare nextVacation as MutableLiveData

    public VacationViewModel(Application application) {
        super(application);
        repository = new VacationRepository(application);
        allVacations = repository.getAllVacations();
        allExcursions = repository.getAllExcursions();
        fetchNextVacation();
        this.application = application;
    }

    public LiveData<List<Vacation>> getAllVacations() {
        return allVacations;
    }

    public LiveData<Vacation> getVacation(int id) {
        return repository.getVacationById(id);
    }

    public void insert(Vacation vacation) {
        repository.insert(vacation);
    }

    public void update(Vacation vacation) {
        repository.update(vacation);
    }

    public void delete(Vacation vacation) {
        repository.delete(vacation);
    }

    public void updateDate(int vacationId, Date date, boolean isStartDate) {
        repository.updateDate(vacationId, date, isStartDate);
    }

    public LiveData<List<Excursion>> getAllExcursions() {
        return allExcursions;
    }

    public LiveData<List<Excursion>> getExcursionsForVacation(int vacationId) {
        return repository.getExcursionsForVacation(vacationId);
    }

    public void insert(Excursion excursion) {
        Log.d("Excursion Vacation ID", "ID: " + excursion.getVacationId());
        repository.insert(excursion);
    }

    public void update(Excursion excursion) {
        repository.update(excursion);
    }

    public void delete(Excursion excursion) {
        repository.delete(excursion);
    }

    private Application application;  // hold reference to the application

    public void logAllVacationIds() {
        allVacations.observeForever(new Observer<List<Vacation>>() {
            @Override
            public void onChanged(List<Vacation> vacations) {
                for (Vacation vacation : vacations) {
                    Log.d("Vacation ID", "ID: " + vacation.getId());
                }
                allVacations.removeObserver(this); // remember to remove this observer to prevent memory leak
            }
        });
    }

    LiveData<Vacation> getNextVacation() {
        return nextVacation;
    }


    // This method fetches the next upcoming vacation by iterating through the list of all vacations
    void fetchNextVacation() {
        allVacations.observeForever(new Observer<List<Vacation>>() {
            @Override
            public void onChanged(List<Vacation> vacations) {
                Vacation next = null;
                Date currentDate = new Date();
                for (Vacation vacation : vacations) {
                    if (vacation.getStartDate().after(currentDate)) {
                        if (next == null || vacation.getStartDate().before(next.getStartDate())) {
                            next = vacation;
                        }
                    }
                }
                nextVacation.setValue(next); // Update nextVacation
                allVacations.removeObserver(this); // Remember to remove this observer to prevent memory leak
            }
        });
    }


    public int countExcursionsForVacation(int vacationId) {
        return repository.countExcursionsForVacation(vacationId);
    }

    public void deleteVacationIfNoExcursions(Vacation vacation) {
        new AsyncTask<Void, Void, Integer>() {
            @Override
            protected Integer doInBackground(Void... voids) {
                return repository.countExcursionsForVacation(vacation.getId());
            }

            @Override
            protected void onPostExecute(Integer count) {
                if (count == 0) {
                    repository.delete(vacation);
                } else {
                    // Handle case where there are excursions for the vacation
                    // Show a Toast message
                    Toast.makeText(application, "Cannot delete vacation, there are excursions attached to it", Toast.LENGTH_LONG).show();
                }
            }
        }.execute();
    }



}