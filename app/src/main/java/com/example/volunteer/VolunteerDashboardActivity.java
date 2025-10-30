package com.example.volunteer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class VolunteerDashboardActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FirebaseFirestore db;
    FirebaseAuth auth;
    DashboardAdapter adapter;
    List<EventModel> registeredEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_dashboard);

        recyclerView = findViewById(R.id.recyclerViewDashboard);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        registeredEvents = new ArrayList<>();

        adapter = new DashboardAdapter(registeredEvents);
        recyclerView.setAdapter(adapter);

        loadRegisteredEvents();
    }

    private void loadRegisteredEvents() {
        String userId = auth.getCurrentUser().getUid();

        db.collection("event_registrations")
                .whereEqualTo("userId", userId)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        registeredEvents.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            String eventId = doc.getString("eventId");

                            // Get full event details
                            db.collection("events").document(eventId)
                                    .get()
                                    .addOnCompleteListener(eventTask -> {
                                        if (eventTask.isSuccessful() && eventTask.getResult().exists()) {
                                            DocumentSnapshot eventDoc = eventTask.getResult();
                                            EventModel event = eventDoc.toObject(EventModel.class);
                                            registeredEvents.add(event);
                                            adapter.notifyDataSetChanged();
                                        }
                                    });
                        }
                    } else {
                        Toast.makeText(VolunteerDashboardActivity.this, "Failed to load registrations", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
