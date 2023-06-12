package com.example.d308;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.d308.model.Excursion;
import com.example.d308.ExcursionViewModel;
import com.example.d308.model.Vacation;

import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class CreateExcursionActivity extends AppCompatActivity {

    public static final String EXTRA_VACATION_ID = "EXTRA_VACATION_ID";
    public static final String EXTRA_VACATION_NAME = "EXTRA_VACATION_NAME";
    public static final String EXTRA_VACATION_START_DATE = "EXTRA_VACATION_START_DATE";
    public static final String EXTRA_VACATION_END_DATE = "EXTRA_VACATION_END_DATE";

    private ExcursionViewModel excursionViewModel;
    private EditText editTextName;
    private EditText editTextDescription;
    private Button dateButton;
    private Button timeButton;
    private Date selectedDate = null;
    private LocalTime selectedTime = null;
    private int vacationId;
    private String vacationName;
    private Date vacationStartDate;
    private Date vacationEndDate;

    private CheckBox alertCheckBox;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_excursion);
        getSupportActionBar().setTitle("Add Excursion");

        Intent intent = getIntent();
        vacationId = intent.getIntExtra(EXTRA_VACATION_ID, -1);
        vacationName = intent.getStringExtra(EXTRA_VACATION_NAME);
        vacationStartDate = (Date) intent.getSerializableExtra(EXTRA_VACATION_START_DATE);
        vacationEndDate = (Date) intent.getSerializableExtra(EXTRA_VACATION_END_DATE);

        editTextName = findViewById(R.id.create_excursion_name);
        editTextDescription = findViewById(R.id.create_excursion_description);
        dateButton = findViewById(R.id.create_excursion_date);
        timeButton = findViewById(R.id.create_excursion_time);
        alertCheckBox = findViewById(R.id.create_excursion_alert);

        TextView vacationNameTextView = findViewById(R.id.vacationNameTextView);
        TextView vacationStartDateTextView = findViewById(R.id.vacationStartDateTextView);
        TextView vacationEndDateTextView = findViewById(R.id.vacationEndDateTextView);

        vacationNameTextView.setText("Vacation Name: " + vacationName);

        SimpleDateFormat format = new SimpleDateFormat("MMM dd, yyyy", Locale.US);

        vacationStartDateTextView.setText("Vacation Start Date: " + format.format(vacationStartDate));
        vacationEndDateTextView.setText("End Date: " + format.format(vacationEndDate));


        excursionViewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(this.getApplication())).get(ExcursionViewModel.class);

        dateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(CreateExcursionActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(year, monthOfYear, dayOfMonth);

                                // Create new calendar for end date and add one day to it
                                Calendar endCalendar = Calendar.getInstance();
                                endCalendar.setTime(vacationEndDate);
                                endCalendar.add(Calendar.DATE, 1);

                                if (calendar.getTime().after(vacationStartDate) && calendar.getTime().before(endCalendar.getTime())) {
                                    selectedDate = calendar.getTime();
                                    dateButton.setText(new SimpleDateFormat("MMMM dd, yyyy").format(selectedDate));
                                } else {
                                    Toast.makeText(CreateExcursionActivity.this, "Excursion date must be between vacation start and end dates.", Toast.LENGTH_SHORT).show();
                                }
                            }
                        }, year, month, day);
                datePickerDialog.show();
            }
        });


        timeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int hour = c.get(Calendar.HOUR_OF_DAY);
                int minute = c.get(Calendar.MINUTE);

                TimePickerDialog timePickerDialog = new TimePickerDialog(CreateExcursionActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                                selectedTime = LocalTime.of(hourOfDay, minute);
                                timeButton.setText(selectedTime.toString());
                            }
                        }, hour, minute, true);
                timePickerDialog.show();
            }
        });
    }

    public void saveExcursion(View view) {
        String name = editTextName.getText().toString();
        String description = editTextDescription.getText().toString();

        if (name.trim().isEmpty() || description.trim().isEmpty()) {
            Toast.makeText(this, "Please insert a name and description", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedDate == null || selectedTime == null) {
            Toast.makeText(this, "Please select a date and time", Toast.LENGTH_SHORT).show();
            return;
        }

        int vacationId = getIntent().getIntExtra(EXTRA_VACATION_ID, -1);
        Log.d("CreateExcursionActivity", "Received vacationId in saveExcursion: " + vacationId);
        Excursion newExcursion = new Excursion();
        newExcursion.setName(name);
        newExcursion.setDescription(description);
        newExcursion.setDate(selectedDate);
        newExcursion.setTime(selectedTime);
        newExcursion.setAlert(alertCheckBox.isChecked()); // Store the state of the CheckBox
        newExcursion.setVacationId(vacationId);

        // Log after setting vacationId
        Log.d("CreateExcursionActivity", "Excursion after setting vacationId: " + newExcursion.toString());

        // Log before inserting
        Log.d("CreateExcursionActivity", "Excursion before insertion: " + newExcursion.toString());

        if (alertCheckBox.isChecked()) {
            Toast.makeText(CreateExcursionActivity.this, "Alert is set", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(CreateExcursionActivity.this, "Alert is turned off", Toast.LENGTH_SHORT).show();
        }

        excursionViewModel.insert(newExcursion);

        finish();
    }

}
