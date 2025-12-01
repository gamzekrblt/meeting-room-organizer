package com.example.meetingroomssimple;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.List;

public class ReservationsActivity extends AppCompatActivity {

    private ListView listRes;
    private Button btnBack;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservations);

        listRes = findViewById(R.id.listRes);
        btnBack = findViewById(R.id.btnBack);
        db = new DatabaseHelper(this);

        loadReservations();

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadReservations() {
        List<Reservation> list = db.getAllReservations();
        List<Room> rooms = db.getAllRooms();

        if (list.isEmpty()) {
            Toast.makeText(this, "No reservations found", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] arr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            Reservation r = list.get(i);
            Room rm = rooms.get(r.getRoomId() - 1);

            arr[i] = rm.getName() + " - " + r.getDate() +
                    " (" + r.getStartTime() + "-" + r.getEndTime() + ")\nReserved by: " + r.getReservedBy();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                arr
        );

        listRes.setAdapter(adapter);
    }
}
