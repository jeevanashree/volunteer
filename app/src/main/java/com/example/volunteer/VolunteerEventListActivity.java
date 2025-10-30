package com.example.volunteer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VolunteerEventListActivity extends AppCompatActivity {

    EditText cityFilter, dateFilter;
    Button btnFilter;
    RecyclerView recyclerView;
    FirebaseFirestore db;
    FirebaseAuth auth;
    EventAdapter adapter;
    List<EventModel> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_event_list);

        cityFilter = findViewById(R.id.cityFilter);
        dateFilter = findViewById(R.id.dateFilter);
        btnFilter = findViewById(R.id.btnFilter);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        eventList = new ArrayList<>();
        adapter = new EventAdapter(eventList, new EventAdapter.OnItemClickListener() {
            @Override
            public void onRegisterClick(EventModel event) {
                registerForEvent(event);
            }
        });

        recyclerView.setAdapter(adapter);

        // Load all events initially
        loadEvents(null, null);

        btnFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String city = cityFilter.getText().toString().trim();
                String date = dateFilter.getText().toString().trim();
                loadEvents(city, date);
            }
        });
    }

    private void loadEvents(String city, String date) {
        db.collection("events")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            eventList.clear();
                            for (QueryDocumentSnapshot doc : task.getResult()) {
                                EventModel event = doc.toObject(EventModel.class);
                                if ((TextUtils.isEmpty(city) || event.getEventCity().equalsIgnoreCase(city))
                                        && (TextUtils.isEmpty(date) || event.getEventDate().equalsIgnoreCase(date))) {
                                    event.setEventId(doc.getId());
                                    eventList.add(event);
                                }
                            }
                            adapter.notifyDataSetChanged();
                        } else {
                            Toast.makeText(VolunteerEventListActivity.this, "Error loading events", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private void registerForEvent(EventModel event) {
        String userId = auth.getCurrentUser().getUid();
        String eventId = event.getEventId();

        Map<String, Object> registration = new HashMap<>();
        registration.put("userId", userId);
        registration.put("eventId", eventId);
        registration.put("eventName", event.getEventName());
        registration.put("timestamp", System.currentTimeMillis());

        new AlertDialog.Builder(this)
                .setTitle("Register for Event")
                .setMessage("Do you want to register for " + event.getEventName() + "?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        db.collection("event_registrations").add(registration)
                                .addOnCompleteListener(task -> {
                                    if (task.isSuccessful()) {
                                        Toast.makeText(VolunteerEventListActivity.this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                                    } else {
                                        Toast.makeText(VolunteerEventListActivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                });
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
