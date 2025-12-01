package com.example.meetingroomssimple;

public class Reservation {
    private int id;
    private int roomId;
    private String date;
    private String startTime;
    private String endTime;
    private String reservedBy;

    public Reservation(int id, int roomId, String date,
                       String startTime, String endTime, String reservedBy) {
        this.id = id;
        this.roomId = roomId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.reservedBy = reservedBy;
    }

    public int getId() { return id; }
    public int getRoomId() { return roomId; }
    public String getDate() { return date; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getReservedBy() { return reservedBy; }
}
