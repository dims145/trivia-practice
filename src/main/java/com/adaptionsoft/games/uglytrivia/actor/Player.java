package com.adaptionsoft.games.uglytrivia.actor;

public class Player {
    private final String name;
    private int places = 0;
    public int purses = 0;
    public boolean inPenaltyBox = false;

    public Player(String name) {
        this.name = name;
    }

    public void addPlaces(int num) {
        places += num;
        places %= 12;
    }

    public int getPlaces() {
        return places;
    }

    @Override
    public String toString() {
        return name;
    }
}
