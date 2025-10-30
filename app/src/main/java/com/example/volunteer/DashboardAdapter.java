package com.example.findmyvolunteer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DashboardAdapter extends RecyclerView.Adapter<DashboardAdapter.ViewHolder> {

    private List<EventModel> eventList;

    public DashboardAdapter(List<EventModel> eventList) {
        this.eventList = eventList;
    }

    @NonNull
    @Override
    public DashboardAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_registered_event, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull DashboardAdapter.ViewHolder holder, int position) {
        EventModel event = eventList.get(position);
        holder.txtEventName.setText(event.getEventName());
        holder.txtEventDate.setText("Date: " + event.getEventDate());
        holder.txtEventCity.setText("City: " + event.getEventCity());
        holder.txtEventVenue.setText("Venue: " + event.getEventVenue());
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtEventName, txtEventDate, txtEventCity, txtEventVenue;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtEventName = itemView.findViewById(R.id.txtEventName);
            txtEventDate = itemView.findViewById(R.id.txtEventDate);
            txtEventCity = itemView.findViewById(R.id.txtEventCity);
            txtEventVenue = itemView.findViewById(R.id.txtEventVenue);
        }
    }
}
