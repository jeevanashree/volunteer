package com.example.volunteer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Nullable;

public class OrganizerDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EventAdapter eventAdapter;
    private List<EventModel> eventList;
    private FirebaseFirestore db;
    private FirebaseAuth auth;
    private FloatingActionButton btnAddEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_organizer_dashboard);

        recyclerView = findViewById(R.id.recyclerViewEvents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAddEvent = findViewById(R.id.btnAddEvent);
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        eventList = new ArrayList<>();

        loadEvents();

        btnAddEvent.setOnClickListener(v ->
                startActivity(new Intent(OrganizerDashboardActivity.this, AddEventActivity.class)));
    }

    private void loadEvents() {
        String userId = auth.getCurrentUser().getUid();
        db.collection("events")
                .whereEqualTo("organizerId", userId)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(this, "Error loading events", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    eventList.clear();
                    for (QueryDocumentSnapshot doc : value) {
                        EventModel event = doc.toObject(EventModel.class);
                        eventList.add(event);
                    }
                    eventAdapter = new EventAdapter(eventList);
                    recyclerView.setAdapter(eventAdapter);
                });
    }
}
