package com.example.d308;

import com.example.d308.VacationViewModel;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;
import android.app.DatePickerDialog;

import com.example.d308.model.Vacation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class EditVacationActivity extends AppCompatActivity {

    private VacationViewModel vacationViewModel;
    private EditText editTextTitle;
    private EditText editTextHotel;
    private Button startDateButton;
    private Button endDateButton;
    private SimpleDateFormat dateFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_vacation);

        // Set the title in the ActionBar
        getSupportActionBar().setTitle("Edit/Update Vacation Information");

        editTextTitle = findViewById(R.id.edit_text_title);
        editTextHotel = findViewById(R.id.edit_text_hotel);
        startDateButton = findViewById(R.id.button_start_date);
        endDateButton = findViewById(R.id.button_end_date);
        Button updateVacationButton = findViewById(R.id.button_update_vacation);
        Button deleteVacationButton = findViewById(R.id.button_delete_vacation);

        dateFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);
        int vacationId = getIntent().getIntExtra("vacation_id", -1);
        if (vacationId != -1) {
            vacationViewModel.getVacation(vacationId).observe(this, new Observer<Vacation>() {
                @Override
                public void onChanged(Vacation vacation) {
                    editTextTitle.setText(vacation.getTitle());
                    editTextHotel.setText(vacation.getHotel());
                    startDateButton.setText("Start Date: " + dateFormat.format(vacation.getStartDate()));
                    endDateButton.setText("End Date: " + dateFormat.format(vacation.getEndDate()));
                }
            });
        }

        startDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(v, true);
            }
        });

        endDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog(v, false);
            }
        });

        updateVacationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTextTitle.getText().toString();
                String hotel = editTextHotel.getText().toString();
                try {
                    Date startDate = dateFormat.parse(startDateButton.getText().toString().replace("Start Date: ", ""));
                    Date endDate = dateFormat.parse(endDateButton.getText().toString().replace("End Date: ", ""));

                    if (startDate.compareTo(endDate) > 0) {
                        Toast.makeText(EditVacationActivity.this, "End date must be after start date", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Vacation updatedVacation = new Vacation(vacationId, title, hotel, startDate, endDate);
                    vacationViewModel.update(updatedVacation);
                    finish(); // close this activity and go back
                } catch (ParseException e) {
                    Toast.makeText(EditVacationActivity.this, "Invalid date format", Toast.LENGTH_SHORT).show();
                }
            }
        });

        deleteVacationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Vacation deletedVacation = new Vacation(vacationId, null, null, null, null);
                vacationViewModel.delete(deletedVacation);

                // Show a toast message
                Toast.makeText(EditVacationActivity.this, "Vacation deleted", Toast.LENGTH_SHORT).show();

                // Create an intent for the new activity
                Intent intent = new Intent(EditVacationActivity.this, VacationListActivity.class);

                // Start the new activity
                startActivity(intent);

                // Make sure to call finish() after starting the new activity if you want this one to close
                finish();
            }
        });
    }

    private void showDatePickerDialog(View v, boolean isStartDate) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(EditVacationActivity.this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                calendar.set(year, month, dayOfMonth);
                Button dateButton = isStartDate ? startDateButton : endDateButton;
                String dateType = isStartDate ? "Start Date: " : "End Date: ";
                dateButton.setText(dateType + dateFormat.format(calendar.getTime()));
            }
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }
}
