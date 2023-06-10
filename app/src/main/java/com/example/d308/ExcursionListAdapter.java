package com.example.d308;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.d308.model.Excursion;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ExcursionListAdapter extends RecyclerView.Adapter<ExcursionListAdapter.ExcursionViewHolder> {
    private List<Excursion> excursions = new ArrayList<>();
    private OnExcursionListener onExcursionListener;

    public ExcursionListAdapter(OnExcursionListener onExcursionListener) {
        this.onExcursionListener = onExcursionListener;
    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.excursion_item, parent, false);
        return new ExcursionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {
        // Define the date format.
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

        Excursion currentExcursion = excursions.get(position);

        String formattedDate = dateFormat.format(currentExcursion.getDate());
        String formattedDateTime = formattedDate + " at " + currentExcursion.getTime().toString();

        holder.textViewName.setText(currentExcursion.getName());
        holder.textViewDescription.setText(currentExcursion.getDescription());
        holder.textViewDate.setText(formattedDateTime);
        // holder.textViewTime.setText(currentExcursion.getTime().toString());
        // bind the listener
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onExcursionListener.onExcursionClick(currentExcursion.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return excursions.size();
    }

    public void setExcursions(List<Excursion> excursions) {
        this.excursions = excursions;
        Log.d("ExcursionListAdapter", "Size of excursions: " + excursions.size());
        notifyDataSetChanged();
    }

    class ExcursionViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewName;
        private TextView textViewDescription;
        private TextView textViewDate;
        private TextView textViewTime;

        public ExcursionViewHolder(View itemView) {
            super(itemView);
            textViewName = itemView.findViewById(R.id.text_view_name);
            textViewDescription = itemView.findViewById(R.id.text_view_description);
            textViewDate = itemView.findViewById(R.id.text_view_date);
            //textViewTime = itemView.findViewById(R.id.text_view_time);
        }
    }
    public interface OnExcursionListener {
        void onExcursionClick(int id);
    }
}
