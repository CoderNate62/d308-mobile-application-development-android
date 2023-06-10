package com.example.d308;

import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308.model.Vacation;

import java.text.DateFormat;
import java.util.List;

public class VacationListAdapter extends RecyclerView.Adapter<VacationListAdapter.VacationViewHolder> {

    private List<Vacation> vacations;

    public static class VacationViewHolder extends RecyclerView.ViewHolder {
        public TextView titleTextView;
        public TextView hotelTextView;
        public TextView datesTextView;
        public View itemView;

        public VacationViewHolder(View view) {
            super(view);
            titleTextView = view.findViewById(R.id.title_text_view);
            hotelTextView = view.findViewById(R.id.hotel_text_view);
            datesTextView = view.findViewById(R.id.dates_text_view);
            itemView = view;
        }
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.vacation_item, parent, false);
        return new VacationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(VacationViewHolder holder, int position) {
        Vacation vacation = vacations.get(position);
        holder.titleTextView.setText(vacation.getTitle());
        holder.hotelTextView.setText(vacation.getHotel());
        holder.datesTextView.setText(
                DateFormat.getDateInstance().format(vacation.getStartDate()) + " - " +
                        DateFormat.getDateInstance().format(vacation.getEndDate()));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(v.getContext(), VacationDetailActivity.class);
                intent.putExtra("vacation_id", vacation.getId());
                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return vacations != null ? vacations.size() : 0;
    }

    public void setVacations(List<Vacation> vacations) {
        this.vacations = vacations;
        Log.d("VacationListAdapter", "Size of vacations: " + vacations.size());
        notifyDataSetChanged();
    }
}
