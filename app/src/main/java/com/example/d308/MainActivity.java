package com.example.d308;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import android.app.DatePickerDialog;
import android.widget.DatePicker;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;

import android.widget.EditText;

import com.example.d308.model.Vacation;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private Calendar selectedStartDate;
    private Calendar selectedEndDate;
    private VacationViewModel vacationViewModel;
    private EditText editTextTitle;
    private EditText editTextHotel;
    private CheckBox alertCheckbox;

    private void scheduleAlarm(Vacation vacation) {
        // Prepare two Intents for the start date and end date
        Intent intentStart = new Intent(this, AlertReceiver.class);
        intentStart.putExtra("vacationTitle", vacation.getTitle());
        intentStart.putExtra("isStarting", true);  // This extra is used to determine if the vacation is starting

        Intent intentEnd = new Intent(this, AlertReceiver.class);
        intentEnd.putExtra("vacationTitle", vacation.getTitle());
        intentEnd.putExtra("isStarting", false);  // This extra is used to determine if the vacation is ending

        // Prepare two PendingIntent that will perform a broadcast
        PendingIntent pendingIntentStart = PendingIntent.getBroadcast(this, vacation.getId(), intentStart, PendingIntent.FLAG_UPDATE_CURRENT);
        PendingIntent pendingIntentEnd = PendingIntent.getBroadcast(this, vacation.getId(), intentEnd, PendingIntent.FLAG_UPDATE_CURRENT);

        // Setup AlarmManager to trigger the AlertReceiver at the start and end dates of the vacation
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        if (alarmManager != null) {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, vacation.getStartDate().getTime(), pendingIntentStart);
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, vacation.getEndDate().getTime(), pendingIntentEnd);
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Initialize Checkbox
        alertCheckbox = findViewById(R.id.alert_checkbox);

        // ActionBar Title
        getSupportActionBar().setTitle("Add New Vacation");

        editTextTitle = findViewById(R.id.edit_text_title);
        editTextHotel = findViewById(R.id.edit_text_hotel);

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);

        Button startDateButton = findViewById(R.id.button_start_date);
        Button endDateButton = findViewById(R.id.button_end_date);
        Button saveVacationButton = findViewById(R.id.button_save_vacation);

        startDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();

                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(
                        MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                selectedStartDate = Calendar.getInstance();
                                selectedStartDate.set(year, month, day);

                                SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());
                                String formattedDate = dateFormat.format(selectedStartDate.getTime());

                                startDateButton.setText("Start Date: " + formattedDate);
                                Toast.makeText(MainActivity.this, "Selected start date: " + formattedDate, Toast.LENGTH_SHORT).show();
                            }
                        },
                        year, month, day);

                dialog.show();
            }
        });

        endDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Perform actions when end date button is clicked
                Calendar calendar = Calendar.getInstance();

                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(
                        MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                // Store the selected date
                                selectedEndDate = Calendar.getInstance();
                                selectedEndDate.set(year, month, day);

                                SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());
                                String formattedDate = dateFormat.format(selectedEndDate.getTime());

                                endDateButton.setText("End Date: " + formattedDate);

                                Toast.makeText(MainActivity.this, "Selected end date: " + formattedDate, Toast.LENGTH_SHORT).show();
                            }
                        },
                        year, month, day);

                dialog.show();
            }
        });

        saveVacationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Perform actions when save vacation button is clicked
                if (selectedStartDate != null && selectedEndDate != null) {
                    if (selectedEndDate.compareTo(selectedStartDate) <= 0) {
                        Toast.makeText(MainActivity.this, "End date must be after start date", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());
                    String formattedStartDate = dateFormat.format(selectedStartDate.getTime());
                    String formattedEndDate = dateFormat.format(selectedEndDate.getTime());

                    // Create a new Vacation
                    Vacation vacation = new Vacation();
                    vacation.setStartDate(selectedStartDate.getTime());
                    vacation.setEndDate(selectedEndDate.getTime());

                    // Title and hotel section

                    // Retrieve title and hotel from user input
                    String title = editTextTitle.getText().toString();
                    String hotel = editTextHotel.getText().toString();

                    // Validate input (ensure it's not empty)
                    if (TextUtils.isEmpty(title) || TextUtils.isEmpty(hotel)) {
                        Toast.makeText(MainActivity.this, "Please enter a title and hotel", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Set the title and hotel
                    vacation.setTitle(title);
                    vacation.setHotel(hotel);

                    // Set alert status
                    boolean alertStatus = alertCheckbox.isChecked();
                    vacation.setAlert(alertStatus);

                    // Use the ViewModel to insert the vacation into the database
                    vacationViewModel.insert(vacation);

                    // Log a message
                    Log.d("MainActivity", "Vacation saved!");

                    // Schedule Alarm if checkbox is selected
                    if(alertCheckbox.isChecked()) {
                        scheduleAlarm(vacation);
                        Toast.makeText(getApplicationContext(), "New vacation added with alert set!", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, "New vacation added!", Toast.LENGTH_SHORT).show();
                    }

                    Toast.makeText(MainActivity.this, "Saved vacation. Start: " + formattedStartDate + " End: " + formattedEndDate, Toast.LENGTH_SHORT).show();

                    // Navigate to the VacationListActivity
                    Intent intent = new Intent(MainActivity.this, VacationListActivity.class);
                    startActivity(intent);

                } else {
                    Toast.makeText(MainActivity.this, "Please select both start and end dates", Toast.LENGTH_LONG).show();
                }
            }
        });


        Button viewVacationsButton = findViewById(R.id.button_view_vacations);
        viewVacationsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, VacationListActivity.class);
                startActivity(intent);
            }
        });
    }
}





