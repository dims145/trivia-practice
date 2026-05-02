package com.adaptionsoft.games.uglytrivia;

import com.adaptionsoft.games.uglytrivia.actor.Player;

import java.util.ArrayList;
import java.util.LinkedList;

public class Game {
    ArrayList<Player> players = new ArrayList<>();

    LinkedList<Object> popQuestions = new LinkedList<>();
    LinkedList<Object> scienceQuestions = new LinkedList<>();
    LinkedList<Object> sportsQuestions = new LinkedList<>();
    LinkedList<Object> rockQuestions = new LinkedList<>();

    int currentPlayer = 0;
    boolean isGettingOutOfPenaltyBox;

    public Game() {
        for (int i = 0; i < 50; i++) {
            popQuestions.addLast("Pop Question " + i);
            scienceQuestions.addLast(("Science Question " + i));
            sportsQuestions.addLast(("Sports Question " + i));
            rockQuestions.addLast("Rock Question " + i);
        }
    }

    public boolean isPlayable() {
        return (players.size() >= 2);
    }

    public boolean add(String playerName) {
        players.add(new Player());

        System.out.println(playerName + " was added");
        System.out.println("They are player number " + players.size());
        return true;
    }

    public void roll(int roll) {
        System.out.println(getPlayer() + " is the current player");
        System.out.println("They have rolled a " + roll);

        if (getPlayer().inPenaltyBox) {
            if (roll % 2 != 0) {
                isGettingOutOfPenaltyBox = true;

                System.out.println(getPlayer() + " is getting out of the penalty box");
                getPlayer().addPlaces(roll);

                System.out.println(getPlayer() + "'s new location is " + getPlayer().getPlaces());
                System.out.println("The category is " + currentCategory());
                askQuestion();
            } else {
                System.out.println(getPlayer() + " is not getting out of the penalty box");
                isGettingOutOfPenaltyBox = false;
            }

        } else {
            getPlayer().addPlaces(roll);

            System.out.println(getPlayer() + "'s new location is " + getPlayer().getPlaces());
            System.out.println("The category is " + currentCategory());
            askQuestion();
        }
    }

    private Player getPlayer() {
        return players.get(currentPlayer);
    }

    private void askQuestion() {
        if (currentCategory().equals("Pop")) System.out.println(popQuestions.removeFirst());
        if (currentCategory().equals("Science")) System.out.println(scienceQuestions.removeFirst());
        if (currentCategory().equals("Sports")) System.out.println(sportsQuestions.removeFirst());
        if (currentCategory().equals("Rock")) System.out.println(rockQuestions.removeFirst());
    }

    private String currentCategory() {
        if (getPlayer().getPlaces() == 0) return "Pop";
        if (getPlayer().getPlaces() == 1) return "Science";
        if (getPlayer().getPlaces() == 2) return "Sports";
        if (getPlayer().getPlaces() == 4) return "Pop";
        if (getPlayer().getPlaces() == 5) return "Science";
        if (getPlayer().getPlaces() == 6) return "Sports";
        if (getPlayer().getPlaces() == 8) return "Pop";
        if (getPlayer().getPlaces() == 9) return "Science";
        if (getPlayer().getPlaces() == 10) return "Sports";
        return "Rock";
    }

    public boolean wasCorrectlyAnswered() {
        if (getPlayer().inPenaltyBox) {
            if (isGettingOutOfPenaltyBox) {
                System.out.println("Answer was correct!!!!");
                getPlayer().purses++;
                System.out.println(getPlayer() + " now has " + getPlayer().purses + " Gold Coins.");

                boolean winner = didPlayerWin();
                currentPlayer++;
                if (currentPlayer == players.size()) currentPlayer = 0;

                return winner;
            } else {
                currentPlayer++;
                if (currentPlayer == players.size()) currentPlayer = 0;
                return true;
            }

        } else {

            System.out.println("Answer was corrent!!!!");
            getPlayer().purses++;
            System.out.println(getPlayer() + " now has " + getPlayer().purses + " Gold Coins.");

            boolean winner = didPlayerWin();
            currentPlayer++;
            if (currentPlayer == players.size()) currentPlayer = 0;

            return winner;
        }
    }

    public boolean wrongAnswer() {
        System.out.println("Question was incorrectly answered");
        System.out.println(getPlayer() + " was sent to the penalty box");
        getPlayer().inPenaltyBox = true;

        currentPlayer++;
        if (currentPlayer == players.size()) currentPlayer = 0;
        return true;
    }

    private boolean didPlayerWin() {
        return !(getPlayer().purses == 6);
    }
}
