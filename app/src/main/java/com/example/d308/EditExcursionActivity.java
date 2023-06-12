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
import com.example.d308.model.Vacation;

import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;


public class EditExcursionActivity extends AppCompatActivity {

    public static final String EXTRA_EXCURSION_ID = "EXTRA_EXCURSION_ID";
    public static final String EXTRA_VACATION_ID = "EXTRA_VACATION_ID";

    private ExcursionViewModel excursionViewModel;
    private VacationViewModel vacationViewModel;
    private Excursion excursion;
    private EditText editTextName;
    private EditText editTextDescription;
    private Button dateButton;
    private Button timeButton;
    private int excursionId;
    private int vacationId;
    private Date selectedDate = null;
    private LocalTime selectedTime = null;

    private Date vacationStartDate;
    private Date vacationEndDate;
    private CheckBox alertCheckBox;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_excursion);

        excursionId = getIntent().getIntExtra(EXTRA_EXCURSION_ID, -1);
        vacationId = getIntent().getIntExtra(EXTRA_VACATION_ID, -1);


        //Set the title in the ActionBar
        getSupportActionBar().setTitle("Edit/Update Excursion Information");

        // Get Excursion ViewModel
        excursionViewModel = new ViewModelProvider(this).get(ExcursionViewModel.class);

        // Get Vacation ViewModel
        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);

        // TextViews for Vacation details
        TextView vacationNameView = findViewById(R.id.view_vacation_name);
        TextView vacationStartDateView = findViewById(R.id.view_vacation_start_date);
        TextView vacationEndDateView = findViewById(R.id.view_vacation_end_date);

        editTextName = findViewById(R.id.edit_excursion_name);
        editTextDescription = findViewById(R.id.edit_excursion_description);
        dateButton = findViewById(R.id.edit_excursion_date);
        timeButton = findViewById(R.id.edit_excursion_time);
        alertCheckBox = findViewById(R.id.checkbox_excursion_alert);

        vacationId = getIntent().getIntExtra(EXTRA_VACATION_ID, -1);
        if (vacationId != -1) {
            vacationViewModel.getVacation(vacationId).observe(this, new Observer<Vacation>() {
                @Override
                public void onChanged(Vacation fetchedVacation) {
                    // Format the vacation dates
                    SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());
                    String startDate = dateFormat.format(fetchedVacation.getStartDate());
                    String endDate = dateFormat.format(fetchedVacation.getEndDate());

                    // Set the vacation start and end dates for use in the date picker dialog
                    vacationStartDate = fetchedVacation.getStartDate();
                    vacationEndDate = fetchedVacation.getEndDate();

                    vacationNameView.setText("Vacation Name: " + fetchedVacation.getTitle());
                    vacationStartDateView.setText("Vacation Start Date: " + startDate);
                    vacationEndDateView.setText("Vacation End Date: " + endDate);
                }
            });
        }

        // Fetch excursionId from intent
        excursionId = getIntent().getIntExtra(EXTRA_EXCURSION_ID, -1);
        excursionViewModel.getExcursion(excursionId).observe(this, new Observer<Excursion>() {
            @Override
            public void onChanged(Excursion fetchedExcursion) {
                excursion = fetchedExcursion;
                if (excursion != null) {
                    editTextName.setText(excursion.getName());
                    editTextDescription.setText(excursion.getDescription());

                    selectedDate = excursion.getDate();
                    selectedTime = excursion.getTime();
                    alertCheckBox.setChecked(excursion.getAlert()); // Set the checkbox value based on stored value

                    if (selectedDate != null) {
                        dateButton.setText(new SimpleDateFormat("MMMM dd, yyyy").format(selectedDate));
                    }

                    if (selectedTime != null) {
                        timeButton.setText(selectedTime.toString());
                    }
                }
            }
        });

        dateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog datePickerDialog = new DatePickerDialog(EditExcursionActivity.this,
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
                                    Toast.makeText(EditExcursionActivity.this, "Excursion date must be between vacation start and end dates.", Toast.LENGTH_SHORT).show();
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

                TimePickerDialog timePickerDialog = new TimePickerDialog(EditExcursionActivity.this,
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

        Excursion updatedExcursion = new Excursion();
        updatedExcursion.setName(name);
        updatedExcursion.setDescription(description);
        updatedExcursion.setDate(selectedDate);
        updatedExcursion.setTime(selectedTime);
        updatedExcursion.setAlert(alertCheckBox.isChecked()); // Store the checkbox state
        updatedExcursion.setId(excursionId);
        updatedExcursion.setVacationId(vacationId);

        // Log before updating
        Log.d("EditExcursionActivity", "Excursion before updating: " + updatedExcursion.toString());

        excursionViewModel.update(updatedExcursion);

        if (alertCheckBox.isChecked()) {
            Toast.makeText(EditExcursionActivity.this, "Alert is set", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(EditExcursionActivity.this, "Alert is turned off", Toast.LENGTH_SHORT).show();
        }

        finish();
    }

}
