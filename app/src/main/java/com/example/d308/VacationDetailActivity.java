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
import com.example.d308.model.Vacation;
import java.text.DateFormat;
import java.util.Calendar;

public class VacationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_VACATION_ID = "EXTRA_VACATION_ID";
    private VacationViewModel vacationViewModel;
    private int vacationId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_detail);

        // Set the title in the ActionBar
        getSupportActionBar().setTitle("Individual Vacation Details");

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);

        TextView titleView = findViewById(R.id.text_view_title);
        TextView hotelView = findViewById(R.id.text_view_hotel);
        TextView startDateView = findViewById(R.id.text_view_start_date);
        TextView endDateView = findViewById(R.id.text_view_end_date);
        TextView alertView = findViewById(R.id.text_view_alert);

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);
        int vacationId = getIntent().getIntExtra("vacation_id", -1);
        if (vacationId != -1) {
            vacationViewModel.getVacation(vacationId).observe(this, new Observer<Vacation>() {
                @Override
                public void onChanged(Vacation vacation) {
                    titleView.setText("Vacation: " + vacation.getTitle());
                    hotelView.setText("Hotel: " + vacation.getHotel());
                    startDateView.setText("Start Date: " + DateFormat.getDateInstance().format(vacation.getStartDate()));
                    endDateView.setText("End Date: " + DateFormat.getDateInstance().format(vacation.getEndDate()));
                    alertView.setText("Alert: " + (vacation.getAlert() ? "On" : "Off"));

                    //Share Button
                    Button shareButton = findViewById(R.id.button_share);
                    shareButton.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            shareVacationDetails(vacation);
                        }
                    });

                }
            });
        }

        Button editButton = findViewById(R.id.button_edit);
        Button backButton = findViewById(R.id.button_back);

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
