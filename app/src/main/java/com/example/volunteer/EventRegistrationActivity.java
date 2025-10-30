package com.example.volunteer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class EventRegistrationActivity extends AppCompatActivity {

    EditText eventName, eventDate, eventVenue, eventDescription, contactEmail, contactPhone, eventCity;
    Button btnSubmit;
    FirebaseFirestore db;
    FirebaseAuth auth;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_registration);

        eventName = findViewById(R.id.eventName);
        eventDate = findViewById(R.id.eventDate);
        eventVenue = findViewById(R.id.eventVenue);
        eventDescription = findViewById(R.id.eventDescription);
        contactEmail = findViewById(R.id.contactEmail);
        contactPhone = findViewById(R.id.contactPhone);
        eventCity = findViewById(R.id.eventCity);
        btnSubmit = findViewById(R.id.btnSubmit);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registerEvent();
            }
        });
    }

    private void registerEvent() {
        String name = eventName.getText().toString().trim();
        String date = eventDate.getText().toString().trim();
        String venue = eventVenue.getText().toString().trim();
        String description = eventDescription.getText().toString().trim();
        String email = contactEmail.getText().toString().trim();
        String phone = contactPhone.getText().toString().trim();
        String city = eventCity.getText().toString().trim();
        String organizerId = auth.getCurrentUser().getUid();

        if (name.isEmpty() || date.isEmpty() || venue.isEmpty() || email.isEmpty() || city.isEmpty()) {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> event = new HashMap<>();
        event.put("eventName", name);
        event.put("eventDate", date);
        event.put("eventVenue", venue);
        event.put("eventDescription", description);
        event.put("contactEmail", email);
        event.put("contactPhone", phone);
        event.put("eventCity", city);
        event.put("organizerId", organizerId);
        event.put("timestamp", System.currentTimeMillis());

        db.collection("events").add(event)
                .addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentReference> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(EventRegistrationActivity.this, "Event Registered Successfully!", Toast.LENGTH_SHORT).show();
                            clearFields();
                        } else {
                            Toast.makeText(EventRegistrationActivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private void clearFields() {
        eventName.setText("");
        eventDate.setText("");
        eventVenue.setText("");
        eventDescription.setText("");
        contactEmail.setText("");
        contactPhone.setText("");
        eventCity.setText("");
    }
}
