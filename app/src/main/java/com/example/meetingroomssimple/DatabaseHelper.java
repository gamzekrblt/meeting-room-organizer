package com.example.meetingroomssimple;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "meeting_rooms.db";
    private static final int DB_VERSION = 2;   // <-- VERSION UPDATED !!!

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Rooms table
        db.execSQL("CREATE TABLE rooms (" +
                "id INTEGER PRIMARY KEY, " +
                "name TEXT, " +
                "capacity INTEGER, " +
                "projector INTEGER)");

        // Reservations table
        db.execSQL("CREATE TABLE reservations (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "roomId INTEGER, " +
                "date TEXT, " +
                "startTime TEXT, " +
                "endTime TEXT, " +
                "reservedBy TEXT)");

        insertDefaultRooms(db);
    }

    private void insertDefaultRooms(SQLiteDatabase db) {
        for (int i = 1; i <= 10; i++) {
            ContentValues v = new ContentValues();
            v.put("id", i);
            v.put("name", "Meeting Room " + i);
            v.put("capacity", 5 + i);
            v.put("projector", i % 2); // 1 = available, 0 = not available
            db.insert("rooms", null, v);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Eski tabloları sil → yenisini oluştur
        db.execSQL("DROP TABLE IF EXISTS reservations");
        db.execSQL("DROP TABLE IF EXISTS rooms");
        onCreate(db);
    }

    // ---- GET ALL ROOMS ----
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM rooms", null);

        if (c.moveToFirst()) {
            do {
                int id = c.getInt(c.getColumnIndexOrThrow("id"));
                String name = c.getString(c.getColumnIndexOrThrow("name"));
                int capacity = c.getInt(c.getColumnIndexOrThrow("capacity"));
                boolean projector = c.getInt(c.getColumnIndexOrThrow("projector")) == 1;

                rooms.add(new Room(id, name, capacity, projector));
            } while (c.moveToNext());
        }

        c.close();
        return rooms;
    }

    // ---- ADD RESERVATION ----
    public long addReservation(int roomId, String date, String start, String end, String reservedBy) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();

        v.put("roomId", roomId);
        v.put("date", date);
        v.put("startTime", start);
        v.put("endTime", end);
        v.put("reservedBy", reservedBy);

        return db.insert("reservations", null, v);
    }

    // ---- GET ALL RESERVATIONS ----
    public List<Reservation> getAllReservations() {
        List<Reservation> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM reservations ORDER BY date ASC, startTime ASC", null);

        if (c.moveToFirst()) {
            do {
                list.add(new Reservation(
                        c.getInt(c.getColumnIndexOrThrow("id")),
                        c.getInt(c.getColumnIndexOrThrow("roomId")),
                        c.getString(c.getColumnIndexOrThrow("date")),
                        c.getString(c.getColumnIndexOrThrow("startTime")),
                        c.getString(c.getColumnIndexOrThrow("endTime")),
                        c.getString(c.getColumnIndexOrThrow("reservedBy"))
                ));
            } while (c.moveToNext());
        }

        c.close();
        return list;
    }
}
