package com.example.meetingroomssimple;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button btnRooms, btnReservations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnRooms = findViewById(R.id.btnRooms);
        btnReservations = findViewById(R.id.btnReservations);

        btnRooms.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RoomsActivity.class));
        });

        btnReservations.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ReservationsActivity.class));
        });
    }
}
