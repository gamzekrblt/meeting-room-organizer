package com.example.meetingroomssimple;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import java.util.Calendar;
import java.util.List;

public class RoomsActivity extends AppCompatActivity {

    private ListView listViewRooms;
    private Button btnBackHome;
    private DatabaseHelper db;
    private List<Room> roomList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rooms);

        listViewRooms = findViewById(R.id.listViewRooms);
        btnBackHome = findViewById(R.id.btnBackHome);

        db = new DatabaseHelper(this);
        roomList = db.getAllRooms();

        RoomAdapter adapter = new RoomAdapter(this, roomList);
        listViewRooms.setAdapter(adapter);

        listViewRooms.setOnItemClickListener((parent, view, position, id) -> {
            Room r = roomList.get(position);
            showReservationDialog(r);
        });

        btnBackHome.setOnClickListener(v -> finish());
    }

    private void showReservationDialog(Room room) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialog = LayoutInflater.from(this).inflate(R.layout.dialog_reservation, null);
        builder.setView(dialog);

        Button btnPickDate = dialog.findViewById(R.id.btnPickDate);
        Button btnPickStart = dialog.findViewById(R.id.btnPickStart);
        Button btnPickEnd = dialog.findViewById(R.id.btnPickEnd);

        TextView tvDate = dialog.findViewById(R.id.tvDate);
        TextView tvStart = dialog.findViewById(R.id.tvStart);
        TextView tvEnd = dialog.findViewById(R.id.tvEnd);

        EditText etReservedBy = dialog.findViewById(R.id.etReservedBy);

        final String[] selectedDate = {""};
        final String[] selectedStart = {""};
        final String[] selectedEnd = {""};

        btnPickDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(RoomsActivity.this, (view, y, m, d) -> {
                selectedDate[0] = String.format("%04d-%02d-%02d", y, m + 1, d);
                tvDate.setText("Selected: " + selectedDate[0]);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnPickStart.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(RoomsActivity.this, (view, h, min) -> {
                selectedStart[0] = String.format("%02d:%02d", h, min);
                tvStart.setText("Selected: " + selectedStart[0]);
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        btnPickEnd.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(RoomsActivity.this, (view, h, min) -> {
                selectedEnd[0] = String.format("%02d:%02d", h, min);
                tvEnd.setText("Selected: " + selectedEnd[0]);
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        builder.setPositiveButton("Save", (d, w) -> {
            String by = etReservedBy.getText().toString().trim();

            if (selectedDate[0].isEmpty() || selectedStart[0].isEmpty()
                    || selectedEnd[0].isEmpty() || by.isEmpty()) {

                Toast.makeText(RoomsActivity.this,
                        "Please fill all fields.", Toast.LENGTH_SHORT).show();
                return;
            }

            db.addReservation(room.getId(), selectedDate[0],
                    selectedStart[0], selectedEnd[0], by);

            Toast.makeText(RoomsActivity.this,
                    "Reservation saved!", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", (d, w) -> d.dismiss());
        builder.create().show();
    }
}
