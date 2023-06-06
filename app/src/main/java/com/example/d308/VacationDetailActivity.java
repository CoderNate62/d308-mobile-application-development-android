package com.example.d308;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.d308.model.Vacation;
import java.util.Calendar;

public class VacationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_VACATION_ID = "EXTRA_VACATION_ID";
    private Vacation vacation; // The vacation object that will be displayed

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_detail);

        // TODO: Get vacation data from database or from Intent extras
        // This is just an example, need to implement the correct way of getting the vacation
        int vacationId = getIntent().getIntExtra(EXTRA_VACATION_ID, -1);
        if (vacationId != -1) {
            // Get the vacation data using the id
            // This should be done in a background thread
            // For the example, it's left as a TODO
            // vacation = repository.getVacationById(vacationId);
        }

        TextView titleView = findViewById(R.id.text_view_title);
        TextView hotelView = findViewById(R.id.text_view_hotel);
        TextView startDateView = findViewById(R.id.text_view_start_date);
        TextView endDateView = findViewById(R.id.text_view_end_date);

        Button startDateButton = findViewById(R.id.button_start_date);
        Button endDateButton = findViewById(R.id.button_end_date);

        // Set the text views to the details of the vacation
        titleView.setText(vacation.getTitle());
        hotelView.setText(vacation.getHotel());

        // TODO: Format the dates into a human-readable format
        startDateView.setText(vacation.getStartDate().toString());
        endDateView.setText(vacation.getEndDate().toString());

        startDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("VacationDetailActivity", "Start Date Button clicked");
                Calendar calendar = Calendar.getInstance();

                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(
                        VacationDetailActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                // You'll want to store this date somewhere and update the UI
                            }
                        },
                        year, month, day);

                dialog.show();
            }
        });

        endDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("VacationDetailActivity", "End Date Button clicked");
                Calendar calendar = Calendar.getInstance();

                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(
                        VacationDetailActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                // You'll want to store this date somewhere and update the UI
                            }
                        },
                        year, month, day);

                dialog.show();
            }
        });
    }
}
