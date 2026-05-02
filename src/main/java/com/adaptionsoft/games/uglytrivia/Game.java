package com.adaptionsoft.games.uglytrivia;

import com.adaptionsoft.games.uglytrivia.actor.Player;

import java.util.ArrayList;
import java.util.LinkedList;
import com.adaptionsoft.games.trivia.Output;
import com.adaptionsoft.games.trivia.ConsoleOutput;

public class Game {
    private final Output output;
    ArrayList<Player> players = new ArrayList<>();

    LinkedList<Object> popQuestions = new LinkedList<>();
    LinkedList<Object> scienceQuestions = new LinkedList<>();
    LinkedList<Object> sportsQuestions = new LinkedList<>();
    LinkedList<Object> rockQuestions = new LinkedList<>();

    int currentPlayer = 0;
    boolean isGettingOutOfPenaltyBox;

    public Game() {
        this(new ConsoleOutput());
    }

    public Game(Output output) {
        this.output = output;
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
        players.add(new Player(playerName));

        output.write(playerName + " was added");
        output.write("They are player number " + players.size());
        return true;
    }

    public void roll(int roll) {
        output.write(getPlayer() + " is the current player");
        output.write("They have rolled a " + roll);

        if (failedGettingOutPenaltyBox(roll)) return;

        getPlayer().addPlaces(roll);

        output.write(getPlayer() + "'s new location is " + getPlayer().getPlaces());
        output.write("The category is " + currentCategory());
        askQuestion();
    }

    private boolean failedGettingOutPenaltyBox(int roll) {
        if (!getPlayer().inPenaltyBox) {
            return false;
        }

        isGettingOutOfPenaltyBox = roll % 2 != 0;
        if (isGettingOutOfPenaltyBox) {
            output.write(getPlayer() + " is getting out of the penalty box");
            return false;
        } else {
            System.out.println(getPlayer() + " is not getting out of the penalty box");
            output.write(getPlayer() + " is not getting out of the penalty box");
            return true;
        }
    }

    private Player getPlayer() {
        return players.get(currentPlayer);
    }

    private void askQuestion() {
        if (currentCategory().equals("Pop")) output.write((String) popQuestions.removeFirst());
        if (currentCategory().equals("Science"))
            output.write((String) scienceQuestions.removeFirst());
        if (currentCategory().equals("Sports"))
            output.write((String) sportsQuestions.removeFirst());
        if (currentCategory().equals("Rock")) output.write((String) rockQuestions.removeFirst());
    }

    private String currentCategory() {
        int category = getPlayer().getPlaces() % 12;
        if (category == 0) return "Pop";
        if (category == 1) return "Science";
        if (category == 2) return "Sports";
        return "Rock";
    }

    public boolean wasCorrectlyAnswered() {
        if (getPlayer().inPenaltyBox && !isGettingOutOfPenaltyBox) {
            nextPlayer();
            return true;
        }

        getPlayer().purses++;
        output.write("Answer was correct!!!!");
        output.write(getPlayer() + " now has " + getPlayer().purses + " Gold Coins.");
        System.out.println(getPlayer() + " now has " + getPlayer().purses + " Gold Coins.");

        boolean winner = didPlayerWin();
        nextPlayer();

        return winner;
    }

    private void nextPlayer() {
        currentPlayer++;
        currentPlayer %= players.size();
    }

    public boolean wrongAnswer() {
        output.write("Question was incorrectly answered");
        output.write(getPlayer() + " was sent to the penalty box");
        getPlayer().inPenaltyBox = true;

        nextPlayer();
        return true;
    }

    private boolean didPlayerWin() {
        return !(getPlayer().purses == 6);
    }
}
