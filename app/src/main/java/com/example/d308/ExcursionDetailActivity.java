package com.example.d308;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.d308.model.Excursion;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class ExcursionDetailActivity extends AppCompatActivity {

    public static final String EXTRA_EXCURSION_ID = "EXTRA_EXCURSION_ID";
    private ExcursionViewModel excursionViewModel;
    private Excursion excursion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_detail);

        // Set the title in the ActionBar
        getSupportActionBar().setTitle("Excursion Details");

        // Get Excursion ViewModel
        excursionViewModel = new ViewModelProvider(this).get(ExcursionViewModel.class);

        TextView excursionNameView = findViewById(R.id.text_view_excursion_name);
        TextView excursionDescriptionView = findViewById(R.id.text_view_excursion_description);

        // NEW: Find your date and time TextViews
        TextView excursionDateView = findViewById(R.id.text_view_excursion_date);
        TextView excursionTimeView = findViewById(R.id.text_view_excursion_time);



        int excursionId = getIntent().getIntExtra(EXTRA_EXCURSION_ID, -1);
        if (excursionId != -1) {
            excursionViewModel.getExcursion(excursionId).observe(this, new Observer<Excursion>() {
                @Override
                public void onChanged(Excursion fetchedExcursion) {
                    if (fetchedExcursion != null) {
                        // assign fetchedExcursion to your field excursion
                        excursion = fetchedExcursion;
                        excursionNameView.setText("Excursion: " + excursion.getName());
                        excursionDescriptionView.setText("Description: " + excursion.getDescription());

                        // Format the date
                        SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
                        String formattedDate = "Date: " + dateFormat.format(excursion.getDate());

                        // Get the time
                        String time = "Time: " + excursion.getTime().toString();

                        // Set the formatted date and time values
                        excursionDateView.setText(formattedDate);
                        excursionTimeView.setText(time);

                        // Handle alert status
                        TextView alertStatusTextView = findViewById(R.id.text_view_excursion_alert);
                        if (excursion.getAlert()) {
                            alertStatusTextView.setText("Alert set for this excursion");
                        } else {
                            alertStatusTextView.setText("No alert set for this excursion");
                        }

                    } else {
                        Toast.makeText(ExcursionDetailActivity.this, "Excursion has been deleted", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                }
            });
        }


        //Buttons and listeners

        Button editButton = findViewById(R.id.button_edit);
        Button deleteButton = findViewById(R.id.button_delete);
        Button toVacationButton = findViewById(R.id.button_to_vacation);

        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ExcursionDetailActivity.this, EditExcursionActivity.class);
                intent.putExtra(EditExcursionActivity.EXTRA_EXCURSION_ID, excursionId);
                intent.putExtra(EditExcursionActivity.EXTRA_VACATION_ID, excursion.getVacationId());
                startActivity(intent);
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (excursion != null) {
                    excursionViewModel.deleteExcursion(excursion);
                    finish();
                }
            }
        });

        toVacationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Ends Excursion activity and takes user back to Vacation
            }
        });
    }
}

