package com.example.d308;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.app.DatePickerDialog;
import android.widget.DatePicker;
import java.util.Calendar;
import android.widget.EditText;

import com.example.d308.model.Vacation;
import com.example.d308.viewmodel.VacationViewModel;

public class MainActivity extends AppCompatActivity {

    private Calendar selectedStartDate;
    private Calendar selectedEndDate;
    private VacationViewModel vacationViewModel;
    private EditText editTextTitle;
    private EditText editTextHotel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTitle = findViewById(R.id.edit_text_title);
        editTextHotel = findViewById(R.id.edit_text_hotel);

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);

        Button startDateButton = findViewById(R.id.button_start_date);
        Button endDateButton = findViewById(R.id.button_end_date);
        Button saveVacationButton = findViewById(R.id.button_save_vacation);

        startDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Perform actions when start date button is clicked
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
                                selectedStartDate = Calendar.getInstance();
                                selectedStartDate.set(year, month, day);
                                Toast.makeText(MainActivity.this, "Selected start date: " + day + "/" + (month + 1) + "/" + year, Toast.LENGTH_SHORT).show();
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
                                Toast.makeText(MainActivity.this, "Selected end date: " + day + "/" + (month + 1) + "/" + year, Toast.LENGTH_SHORT).show();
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
                    String startDateString = selectedStartDate.get(Calendar.DAY_OF_MONTH) + "/" +
                            (selectedStartDate.get(Calendar.MONTH) + 1) + "/" +
                            selectedStartDate.get(Calendar.YEAR);
                    String endDateString = selectedEndDate.get(Calendar.DAY_OF_MONTH) + "/" +
                            (selectedEndDate.get(Calendar.MONTH) + 1) + "/" +
                            selectedEndDate.get(Calendar.YEAR);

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

                    // Use the ViewModel to insert the vacation into the database
                    vacationViewModel.insert(vacation);

                    Toast.makeText(MainActivity.this, "Saved vacation. Start: " + startDateString + " End: " + endDateString, Toast.LENGTH_SHORT).show();

                } else {
                    Toast.makeText(MainActivity.this, "Please select both start and end dates", Toast.LENGTH_SHORT).show();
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

