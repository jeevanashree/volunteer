package com.example.volunteer;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class RoleSelectionActivity extends AppCompatActivity {

    Button btnVolunteer, btnOrganizer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        btnVolunteer = findViewById(R.id.btnVolunteer);
        btnOrganizer = findViewById(R.id.btnOrganizer);

        // If Volunteer selected
        btnVolunteer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RoleSelectionActivity.this, LoginActivity.class);
                intent.putExtra("ROLE", "volunteer");
                startActivity(intent);
            }
        });

        // If Organizer selected
        btnOrganizer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RoleSelectionActivity.this, LoginActivity.class);
                intent.putExtra("ROLE", "organizer");
                startActivity(intent);
            }
        });
    }
}
