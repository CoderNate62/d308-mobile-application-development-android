package com.example.d308;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308.model.Excursion;

public class ExcursionListActivity extends AppCompatActivity implements ExcursionListAdapter.OnExcursionListener  {

    public static final String EXTRA_VACATION_ID = "com.example.d308.EXTRA_VACATION_ID";

    private ExcursionViewModel excursionViewModel;
    private RecyclerView recyclerView;
    private ExcursionListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_list);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ExcursionListAdapter(this);
        recyclerView.setAdapter(adapter);

        excursionViewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(this.getApplication())).get(ExcursionViewModel.class);

        Intent intent = getIntent();
        if (intent.hasExtra(EXTRA_VACATION_ID)) {
            int vacationId = intent.getIntExtra(EXTRA_VACATION_ID, -1);
            excursionViewModel.getExcursionsForVacation(vacationId).observe(this, excursions -> {
                // Update RecyclerView
                Log.d("ExcursionListActivity", "Before setting data to adapter");
                adapter.setExcursions(excursions);
                Log.d("ExcursionListActivity", "After setting data to adapter");
            });
        }
    }

    @Override
    public void onExcursionClick(int id) {
        Intent intent = new Intent(this, ExcursionDetailActivity.class);
        intent.putExtra(ExcursionDetailActivity.EXTRA_EXCURSION_ID, id);
        startActivity(intent);
    }
}
