package com.adaptionsoft.games.uglytrivia;

import java.util.ArrayList;
import java.util.LinkedList;
import com.adaptionsoft.games.trivia.Output;
import com.adaptionsoft.games.trivia.ConsoleOutput;
import com.adaptionsoft.games.uglytrivia.actor.Player;

public class Game {
    private final Output output;
    ArrayList<Player> players = new ArrayList<>();

    LinkedList<String> popQuestions = new LinkedList<>();
    LinkedList<String> scienceQuestions = new LinkedList<>();
    LinkedList<String> sportsQuestions = new LinkedList<>();
    LinkedList<String> rockQuestions = new LinkedList<>();

    int currentPlayer = 0;
    boolean isGettingOutOfPenaltyBox;

    public Game() {
        this(new ConsoleOutput());
    }

    public Game(Output output) {
        this.output = output;
        initializeQuestions();
    }

    private void initializeQuestions() {
        for (int i = 0; i < 50; i++) {
            popQuestions.addLast("Pop Question " + i);
            scienceQuestions.addLast("Science Question " + i);
            sportsQuestions.addLast("Sports Question " + i);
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
        output.write(getCurrentPlayer() + " is the current player");
        output.write("They have rolled a " + roll);

        if (failedGettingOutPenaltyBox(roll)) {
            return;
        }

        getCurrentPlayer().addPlaces(roll);

        output.write(getCurrentPlayer() + "'s new location is " + getCurrentPlayer().places);
        output.write("The category is " + currentCategory(getCurrentPlayer().places));
        askQuestion(getCurrentPlayer().places);
    }

    private boolean failedGettingOutPenaltyBox(int roll) {
        if (!getCurrentPlayer().inPenaltyBox) {
            return false;
        }

        isGettingOutOfPenaltyBox = roll % 2 != 0;
        if (isGettingOutOfPenaltyBox) {
            output.write(getCurrentPlayer() + " is getting out of the penalty box");
            return false;
        } else {
            output.write(getCurrentPlayer() + " is not getting out of the penalty box");
            return true;
        }
    }

    private Player getCurrentPlayer() {
        return players.get(currentPlayer);
    }

    private void askQuestion(int places) {
        String question = "";

        if (currentCategory(places).equals("Pop")) question = popQuestions.removeFirst();
        if (currentCategory(places).equals("Science")) question = scienceQuestions.removeFirst();
        if (currentCategory(places).equals("Sports")) question = sportsQuestions.removeFirst();
        if (currentCategory(places).equals("Rock")) question = rockQuestions.removeFirst();

        output.write(question);
    }

    private String currentCategory(int places) {
        int category = places % 4;
        if (category == 0) return "Pop";
        if (category == 1) return "Science";
        if (category == 2) return "Sports";
        return "Rock";
    }

    public boolean wasCorrectlyAnswered() {
        if (!getCurrentPlayer().inPenaltyBox) {
            return isWinner();
        }

        if (isGettingOutOfPenaltyBox) {
            return isWinner();
        } else {
            nextPlayer();
            return true;
        }
    }

    private void nextPlayer() {
        currentPlayer++;
        if (currentPlayer == players.size()) currentPlayer = 0;
    }

    private boolean isWinner() {
        getCurrentPlayer().purses++;
        output.write("Answer was correct!!!!");
        output.write(getCurrentPlayer() + " now has " + getCurrentPlayer().purses + " Gold Coins.");

        boolean winner = didPlayerWin();
        nextPlayer();
        return winner;
    }

    public boolean wrongAnswer() {
        output.write("Question was incorrectly answered");
        output.write(getCurrentPlayer() + " was sent to the penalty box");
        getCurrentPlayer().inPenaltyBox = true;

        nextPlayer();
        return true;
    }

    private boolean didPlayerWin() {
        return !(getCurrentPlayer().purses == 6);
    }
}
