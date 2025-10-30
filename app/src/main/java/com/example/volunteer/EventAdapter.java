package com.example.volunteer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    public interface OnItemClickListener {
        void onRegisterClick(EventModel event);
    }

    private List<EventModel> eventList;
    private OnItemClickListener listener;

    public EventAdapter(List<EventModel> eventList, OnItemClickListener listener) {
        this.eventList = eventList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        EventModel event = eventList.get(position);
        holder.txtName.setText(event.getEventName());
        holder.txtDate.setText(event.getEventDate());
        holder.txtVenue.setText(event.getEventVenue());
        holder.txtCity.setText(event.getEventCity());
        holder.txtDesc.setText(event.getEventDescription());
        holder.btnRegister.setOnClickListener(v -> listener.onRegisterClick(event));
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtDate, txtVenue, txtCity, txtDesc;
        Button btnRegister;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtEventName);
            txtDate = itemView.findViewById(R.id.txtEventDate);
            txtVenue = itemView.findViewById(R.id.txtEventVenue);
            txtCity = itemView.findViewById(R.id.txtEventCity);
            txtDesc = itemView.findViewById(R.id.txtEventDesc);
            btnRegister = itemView.findViewById(R.id.btnRegister);
        }
    }
}
