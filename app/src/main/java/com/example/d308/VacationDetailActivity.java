package com.example.d308;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308.model.Excursion;
import com.example.d308.model.Vacation;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


public class VacationDetailActivity extends AppCompatActivity implements ExcursionListAdapter.OnExcursionListener {

    public static final String EXTRA_VACATION_ID = "EXTRA_VACATION_ID";
    public static final String EXTRA_VACATION_NAME = "EXTRA_VACATION_NAME";
    public static final String EXTRA_VACATION_START_DATE = "EXTRA_VACATION_START_DATE";
    public static final String EXTRA_VACATION_END_DATE = "EXTRA_VACATION_END_DATE";
    private VacationViewModel vacationViewModel;

    private ExcursionViewModel excursionViewModel;

    private int vacationId;
    private String vacationName;
    private Date vacationStartDate;
    private Date vacationEndDate;
    private TextView excursionTitle;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_detail);

        // Set the title in the ActionBar
        getSupportActionBar().setTitle("Individual Vacation Details");

        excursionTitle = findViewById(R.id.excursionTitle);

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);
        excursionViewModel = new ViewModelProvider(this).get(ExcursionViewModel.class);

        vacationViewModel.logAllVacationIds();

        // Initialize RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Pass this as an argument to the adapter
        ExcursionListAdapter adapter = new ExcursionListAdapter(this);
        recyclerView.setAdapter(adapter);

        TextView titleView = findViewById(R.id.text_view_title);
        TextView hotelView = findViewById(R.id.text_view_hotel);
        TextView startDateView = findViewById(R.id.text_view_start_date);
        TextView endDateView = findViewById(R.id.text_view_end_date);
        TextView alertView = findViewById(R.id.text_view_alert);

        vacationId = getIntent().getIntExtra("vacation_id", -1);
        Log.d("VacationDetailActivity", "VacationId: " + vacationId);
        if (vacationId != -1) {
            vacationViewModel.getVacation(vacationId).observe(this, new Observer<Vacation>() {

                @Override
                public void onChanged(Vacation vacation) {
                    if (vacation != null) {
                        Log.d("Vacation ID", "ID: " + vacation.getId());

                        titleView.setText("Vacation: " + vacation.getTitle());
                        hotelView.setText("Hotel: " + vacation.getHotel());
                        startDateView.setText("Start Date: " + DateFormat.getDateInstance().format(vacation.getStartDate()));
                        endDateView.setText("End Date: " + DateFormat.getDateInstance().format(vacation.getEndDate()));
                        alertView.setText("Alert: " + (vacation.getAlert() ? "On" : "Off"));

                        // Update your class-level variables
                        vacationName = vacation.getTitle();
                        vacationStartDate = vacation.getStartDate();
                        vacationEndDate = vacation.getEndDate();

                        //Share Button
                        Button shareButton = findViewById(R.id.button_share);
                        shareButton.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                shareVacationDetails(vacation);
                            }
                        });

                        // Fetch the excursions for the vacation
                        Log.d("VacationDetailActivity", "Fetching excursions for VacationId: " + vacationId);
                        excursionViewModel.getExcursionsForVacation(vacationId).observe(VacationDetailActivity.this, new Observer<List<Excursion>>() {
                            @Override
                            public void onChanged(List<Excursion> excursions) {
                                Log.d("VacationDetailActivity", "Fetched excursions: " + excursions.toString());
                                for (Excursion excursion : excursions) {
                                    Log.d("Excursion Vacation ID", "ID: " + excursion.getVacationId());
                                }
                                adapter.setExcursions(excursions);

                                // Check if there are excursions
                                if (excursions.size() > 0) {
                                    // make the TextView visible
                                    excursionTitle.setVisibility(View.VISIBLE);
                                    excursionTitle.setText("Excursions for this vacation: ");
                                } else {
                                    // make the TextView visible
                                    excursionTitle.setVisibility(View.VISIBLE);
                                    excursionTitle.setText("No excursions added yet.");
                                }
                            }
                        });
                    } else {
                        // Handle the case when vacation is null. Possibly close this activity and go back to the list
                        Log.d("VacationDetailActivity", "Vacation is null. Finishing the activity.");
                        finish();
                    }
                }
            });
        }

        //Buttons and listeners

        Button editButton = findViewById(R.id.button_edit);
        Button backButton = findViewById(R.id.button_back);
        Button addExcursionButton = findViewById(R.id.button_add_excursion);

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationDetailActivity.this, EditVacationActivity.class);
                intent.putExtra(EditVacationActivity.EXTRA_VACATION_ID, vacationId);
                startActivity(intent);
            }
        });
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        addExcursionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationDetailActivity.this, CreateExcursionActivity.class);
                intent.putExtra(CreateExcursionActivity.EXTRA_VACATION_ID, vacationId);
                intent.putExtra(CreateExcursionActivity.EXTRA_VACATION_NAME, vacationName);
                intent.putExtra(CreateExcursionActivity.EXTRA_VACATION_START_DATE, vacationStartDate);
                intent.putExtra(CreateExcursionActivity.EXTRA_VACATION_END_DATE, vacationEndDate);
                startActivity(intent);

            }
        });
    }

    @Override
    public void onExcursionClick(int id) {
        Intent intent = new Intent(this, ExcursionDetailActivity.class);
        intent.putExtra(ExcursionDetailActivity.EXTRA_EXCURSION_ID, id);
        startActivity(intent);
    }

    private void showDatePickerDialog(boolean isStartDate, int vacationId) {
        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                VacationDetailActivity.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                        Calendar selectedDate = Calendar.getInstance();
                        selectedDate.set(year, month, day);
                        vacationViewModel.updateDate(vacationId, selectedDate.getTime(), isStartDate);
                    }
                },
                year, month, day);

        dialog.show();
    }

    private void shareVacationDetails(Vacation vacation) {
        String vacationDetails = "Vacation: " + vacation.getTitle() + "\n" +
                "Hotel: " + vacation.getHotel() + "\n" +
                "Start Date: " + DateFormat.getDateInstance().format(vacation.getStartDate()) + "\n" +
                "End Date: " + DateFormat.getDateInstance().format(vacation.getEndDate()) + "\n" +
                "Alert: " + (vacation.getAlert() ? "Set" : "Not Set");

        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, vacationDetails);
        sendIntent.setType("text/plain");

        Intent shareIntent = Intent.createChooser(sendIntent, null);
        startActivity(shareIntent);
    }
}

