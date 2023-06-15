package com.example.d308.repository;

import android.app.Application;
import android.os.AsyncTask;
import android.util.Log;

import androidx.lifecycle.LiveData;

import com.example.d308.dao.ExcursionDao;
import com.example.d308.database.AppDatabase;
import com.example.d308.model.Excursion;

import java.util.List;

public class ExcursionRepository {
    private ExcursionDao excursionDao;
    private LiveData<List<Excursion>> allExcursions;

    public int countExcursionsForVacation(int vacationId) {
        return excursionDao.countExcursionsForVacation(vacationId);
    }

    public ExcursionRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        excursionDao = database.excursionDao();
        allExcursions = excursionDao.getAll();
    }

    public void insert(Excursion excursion) {
        Log.d("ExcursionRepository", "Inserting excursion: " + excursion.toString());
        new InsertExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public void update(Excursion excursion) {
        new UpdateExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public void deleteExcursion(Excursion excursion) {
        new DeleteExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public void delete(Excursion excursion) {
        new DeleteExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public LiveData<List<Excursion>> getAllExcursions() {
        return allExcursions;
    }

    public LiveData<List<Excursion>> getExcursionsForVacation(int vacationId) {
        return excursionDao.getExcursionsForVacation(vacationId);
    }

    public LiveData<Excursion> getExcursion(int id) {
        return excursionDao.getExcursion(id);
    }

    private static class InsertExcursionAsyncTask extends AsyncTask<Excursion, Void, Void> {
        private ExcursionDao excursionDao;

        private InsertExcursionAsyncTask(ExcursionDao excursionDao) {
            this.excursionDao = excursionDao;
        }

        @Override
        protected Void doInBackground(Excursion... excursions) {
            excursionDao.insert(excursions[0]);
            Log.d("ExcursionRepository", "Inserting excursion: " + excursions[0].getName()); // Add this line
            return null;
        }
    }

    private static class UpdateExcursionAsyncTask extends AsyncTask<Excursion, Void, Void> {
        private ExcursionDao excursionDao;

        private UpdateExcursionAsyncTask(ExcursionDao excursionDao) {
            this.excursionDao = excursionDao;
        }

        @Override
        protected Void doInBackground(Excursion... excursions) {
            excursionDao.update(excursions[0]);
            return null;
        }
    }

    private static class DeleteExcursionAsyncTask extends AsyncTask<Excursion, Void, Void> {
        private ExcursionDao excursionDao;

        private DeleteExcursionAsyncTask(ExcursionDao excursionDao) {
            this.excursionDao = excursionDao;
        }

        @Override
        protected Void doInBackground(Excursion... excursions) {
            excursionDao.delete(excursions[0]);
            return null;
        }
    }
}
