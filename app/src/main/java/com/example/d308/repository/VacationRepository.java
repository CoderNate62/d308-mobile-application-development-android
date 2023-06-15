package com.example.d308.repository;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import com.example.d308.dao.ExcursionDao;
import com.example.d308.dao.VacationDao;
import com.example.d308.database.AppDatabase;
import com.example.d308.model.Excursion;
import com.example.d308.model.Vacation;

import java.util.Date;
import java.util.List;

public class VacationRepository {
    private VacationDao vacationDao;
    private ExcursionDao excursionDao;
    private LiveData<List<Vacation>> allVacations;
    private LiveData<List<Excursion>> allExcursions;

    private static class DateUpdate {
        private int vacationId;
        private Date date;

        private DateUpdate(int vacationId, Date date) {
            this.vacationId = vacationId;
            this.date = date;
        }

        public int getVacationId() {
            return vacationId;
        }

        public Date getDate() {
            return date;
        }
    }

    public VacationRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        vacationDao = database.vacationDao();
        excursionDao = database.excursionDao();
        allVacations = vacationDao.getAll();
        allExcursions = excursionDao.getAll();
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

    public void updateDate(int vacationId, Date date, boolean isStartDate) {
        new UpdateDateAsyncTask(vacationDao, isStartDate).execute(new DateUpdate(vacationId, date));
    }

    private static class UpdateDateAsyncTask extends AsyncTask<DateUpdate, Void, Void> {
        private VacationDao vacationDao;
        private boolean isStartDate;

        private UpdateDateAsyncTask(VacationDao vacationDao, boolean isStartDate) {
            this.vacationDao = vacationDao;
            this.isStartDate = isStartDate;
        }

        @Override
        protected Void doInBackground(DateUpdate... dateUpdates) {
            if (isStartDate) {
                vacationDao.updateStartDate(dateUpdates[0].getVacationId(), dateUpdates[0].getDate());
            } else {
                vacationDao.updateEndDate(dateUpdates[0].getVacationId(), dateUpdates[0].getDate());
            }
            return null;
        }
    }
    public LiveData<List<Excursion>> getAllExcursions() {
        return allExcursions;
    }

    public LiveData<List<Excursion>> getExcursionsForVacation(int vacationId) {
        return excursionDao.getExcursionsForVacation(vacationId);
    }

    public void insert(Excursion excursion) {
        new InsertExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public void update(Excursion excursion) {
        new UpdateExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public void delete(Excursion excursion) {
        new DeleteExcursionAsyncTask(excursionDao).execute(excursion);
    }

    public LiveData<Vacation> getNextVacation(Date currentDate) {
        return vacationDao.getNextVacation(currentDate);
    }

    public int countExcursionsForVacation(int vacationId) {
        return excursionDao.countExcursionsForVacation(vacationId);
    }

    private static class InsertExcursionAsyncTask extends AsyncTask<Excursion, Void, Void> {
        private ExcursionDao excursionDao;

        private InsertExcursionAsyncTask(ExcursionDao excursionDao) {
            this.excursionDao = excursionDao;
        }

        @Override
        protected Void doInBackground(Excursion... excursions) {
            excursionDao.insert(excursions[0]);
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
