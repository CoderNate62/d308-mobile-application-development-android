package com.example.d308.repository;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import com.example.d308.dao.VacationDao;
import com.example.d308.database.AppDatabase;
import com.example.d308.model.Vacation;

import java.util.List;

public class VacationRepository {
    private VacationDao vacationDao;
    private LiveData<List<Vacation>> allVacations;

    public VacationRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        vacationDao = database.vacationDao();
        allVacations = vacationDao.getAll();
    }

    public LiveData<Vacation> getVacationById(int id) {
        return vacationDao.getById(id);
    }

    public void insert(Vacation vacation) {
        new InsertVacationAsyncTask(vacationDao).execute(vacation);
    }

    public void update(Vacation vacation) {
        new UpdateVacationAsyncTask(vacationDao).execute(vacation);
    }

    public void delete(Vacation vacation) {
        new DeleteVacationAsyncTask(vacationDao).execute(vacation);
    }

    public LiveData<List<Vacation>> getAllVacations() {
        return allVacations;
    }

    public LiveData<Vacation> getVacation(int id) {
        return vacationDao.getById(id);
    }

    private static class InsertVacationAsyncTask extends AsyncTask<Vacation, Void, Void> {
        private VacationDao vacationDao;

        private InsertVacationAsyncTask(VacationDao vacationDao) {
            this.vacationDao = vacationDao;
        }

        @Override
        protected Void doInBackground(Vacation... vacations) {
            vacationDao.insert(vacations[0]);
            return null;
        }
    }

    private static class UpdateVacationAsyncTask extends AsyncTask<Vacation, Void, Void> {
        private VacationDao vacationDao;

        private UpdateVacationAsyncTask(VacationDao vacationDao) {
            this.vacationDao = vacationDao;
        }

        @Override
        protected Void doInBackground(Vacation... vacations) {
            vacationDao.update(vacations[0]);
            return null;
        }
    }

    private static class DeleteVacationAsyncTask extends AsyncTask<Vacation, Void, Void> {
        private VacationDao vacationDao;

        private DeleteVacationAsyncTask(VacationDao vacationDao) {
            this.vacationDao = vacationDao;
        }

        @Override
        protected Void doInBackground(Vacation... vacations) {
            vacationDao.delete(vacations[0]);
            return null;
        }
    }
}
