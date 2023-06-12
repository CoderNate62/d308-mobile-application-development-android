package com.example.d308;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.d308.MainActivity;
import com.example.d308.VacationListActivity;
import com.example.d308.model.Vacation;

import java.text.SimpleDateFormat;

public class HomeActivity extends AppCompatActivity {
    private TextView upcomingVacationTextView; // Define here
    private VacationViewModel vacationViewModel;
    private SimpleDateFormat formatter = new SimpleDateFormat("MMMM dd, yyyy");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize here
        upcomingVacationTextView = findViewById(R.id.upcoming_vacation);

        // Initialize your ViewModel
        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);


        upcomingVacationTextView = findViewById(R.id.upcoming_vacation);
        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);
        vacationViewModel.getNextVacation().observe(this, new Observer<Vacation>() {
            @Override
            public void onChanged(Vacation vacation) {
                if (vacation != null) {
                    // Display vacation details on upcomingVacationTextView
                    String vacationDetails = String.format("Next Upcoming Vacation: %s \nFrom: %s - To: %s", vacation.getTitle(), formatter.format(vacation.getStartDate()), formatter.format(vacation.getEndDate()));
                    upcomingVacationTextView.setText(vacationDetails);
                } else {
                    upcomingVacationTextView.setText("No upcoming vacations.");
                }
            }
        });

        Button viewVacationsButton = findViewById(R.id.button_view_vacations);
        viewVacationsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, VacationListActivity.class);
                startActivity(intent);
            }
        });

        Button createVacationButton = findViewById(R.id.button_create_vacation);
        createVacationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
