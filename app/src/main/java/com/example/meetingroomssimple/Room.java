package com.example.meetingroomssimple;

public class Room {
    private int id;
    private String name;
    private int capacity;
    private boolean projector;

    public Room(int id, String name, int capacity, boolean projector) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.projector = projector;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public boolean hasProjector() { return projector; }

    @Override
    public String toString() {
        return name;
    }
}
