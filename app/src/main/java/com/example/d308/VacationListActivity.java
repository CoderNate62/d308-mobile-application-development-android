package com.example.d308;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308.model.Vacation;

import java.util.List;

public class VacationListActivity extends AppCompatActivity {

    private VacationViewModel vacationViewModel;
    private VacationListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        // ActionBar Title
        getSupportActionBar().setTitle("Current Vacations List");

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VacationListAdapter();
        recyclerView.setAdapter(adapter);

        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);
        vacationViewModel.getAllVacations().observe(this, new Observer<List<Vacation>>() {
            @Override
            public void onChanged(List<Vacation> vacations) {
                Log.d("VacationListActivity", "Before setting data to adapter");
                adapter.setVacations(vacations);
                Log.d("VacationListActivity", "After setting data to adapter");
            }
        });

        Button backButton = findViewById(R.id.back_to_main_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationListActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
