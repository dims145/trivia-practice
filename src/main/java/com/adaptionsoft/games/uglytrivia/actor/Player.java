package com.adaptionsoft.games.uglytrivia.actor;

public class Player {
    public String name;
    public int places = 0;
    public int purses = 0;
    public boolean inPenaltyBox = false;

    public Player(String name) {
        this.name = name;
    }

    public void addPlaces(int roll) {
        this.places += roll;
        this.places %= 12;
    }

    public int getPlaces() {
        return this.places;
    }

    public String toString() {
        return name;
    }
}
