package com.adaptionsoft.games.uglytrivia;

import java.util.ArrayList;
import java.util.LinkedList;
import com.adaptionsoft.games.trivia.Output;
import com.adaptionsoft.games.trivia.ConsoleOutput;
import com.adaptionsoft.games.uglytrivia.actor.Player;

public class Game {
    private final Output output;
    ArrayList<Player> playersMod = new ArrayList<>();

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
        return (playersMod.size() >= 2);
    }

    public boolean add(String playerName) {
        playersMod.add(new Player(playerName));

        output.write(playerName + " was added");
        output.write("They are player number " + playersMod.size());
        return true;
    }

    public void roll(int roll) {
        output.write(getCurrentPlayer() + " is the current player");
        output.write("They have rolled a " + roll);

        if (getCurrentPlayer().inPenaltyBox) {
            if (roll % 2 != 0) {
                isGettingOutOfPenaltyBox = true;

                output.write(getCurrentPlayer() + " is getting out of the penalty box");
                getCurrentPlayer().places = getCurrentPlayer().places + roll;
                if (getCurrentPlayer().places > 11)
                    getCurrentPlayer().places = getCurrentPlayer().places - 12;

                output.write(
                        getCurrentPlayer() + "'s new location is " + getCurrentPlayer().places);
                output.write("The category is " + currentCategory());
                askQuestion();
            } else {
                output.write(getCurrentPlayer() + " is not getting out of the penalty box");
                isGettingOutOfPenaltyBox = false;
            }

        } else {

            getCurrentPlayer().places = getCurrentPlayer().places + roll;
            if (getCurrentPlayer().places > 11)
                getCurrentPlayer().places = getCurrentPlayer().places - 12;

            output.write(getCurrentPlayer() + "'s new location is " + getCurrentPlayer().places);
            output.write("The category is " + currentCategory());
            askQuestion();
        }
    }

    private Player getCurrentPlayer() {
        return playersMod.get(currentPlayer);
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
        if (getCurrentPlayer().places == 0) return "Pop";
        if (getCurrentPlayer().places == 4) return "Pop";
        if (getCurrentPlayer().places == 8) return "Pop";
        if (getCurrentPlayer().places == 1) return "Science";
        if (getCurrentPlayer().places == 5) return "Science";
        if (getCurrentPlayer().places == 9) return "Science";
        if (getCurrentPlayer().places == 2) return "Sports";
        if (getCurrentPlayer().places == 6) return "Sports";
        if (getCurrentPlayer().places == 10) return "Sports";
        return "Rock";
    }

    public boolean wasCorrectlyAnswered() {
        if (getCurrentPlayer().inPenaltyBox) {
            if (isGettingOutOfPenaltyBox) {
                output.write("Answer was correct!!!!");
                getCurrentPlayer().purses++;
                output.write(
                        getCurrentPlayer()
                                + " now has "
                                + getCurrentPlayer().purses
                                + " Gold Coins.");

                boolean winner = didPlayerWin();
                currentPlayer++;
                if (currentPlayer == playersMod.size()) currentPlayer = 0;

                return winner;
            } else {
                currentPlayer++;
                if (currentPlayer == playersMod.size()) currentPlayer = 0;
                return true;
            }

        } else {

            output.write("Answer was correct!!!!");
            getCurrentPlayer().purses++;
            output.write(
                    getCurrentPlayer() + " now has " + getCurrentPlayer().purses + " Gold Coins.");

            boolean winner = didPlayerWin();
            currentPlayer++;
            if (currentPlayer == playersMod.size()) currentPlayer = 0;

            return winner;
        }
    }

    public boolean wrongAnswer() {
        output.write("Question was incorrectly answered");
        output.write(getCurrentPlayer() + " was sent to the penalty box");
        getCurrentPlayer().inPenaltyBox = true;

        currentPlayer++;
        if (currentPlayer == playersMod.size()) currentPlayer = 0;
        return true;
    }

    private boolean didPlayerWin() {
        return !(getCurrentPlayer().purses == 6);
    }
}
