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
            rockQuestions.addLast(createRockQuestion(i));
        }
    }

    public String createRockQuestion(int index) {
        return "Rock Question " + index;
    }

    public boolean isPlayable() {
        return (players.size() >= 2);
    }

    public boolean add(String playerName) {
        Player player = new Player();
        player.places = 0;
        player.purses = 0;
        player.inPenaltyBox = false;
        players.add(player);

        System.out.println(playerName + " was added");
        System.out.println("They are player number " + players.size());
        return true;
    }

    private Player getCurrentPlayer(int currentPlayer) {
        return players.get(currentPlayer);
    }

    public void roll(int roll) {
        System.out.println(players.get(currentPlayer) + " is the current player");
        System.out.println("They have rolled a " + roll);

        if (getCurrentPlayer(currentPlayer).inPenaltyBox) {
            if (roll % 2 != 0) {
                isGettingOutOfPenaltyBox = true;

                System.out.println(
                        players.get(currentPlayer) + " is getting out of the penalty box");
                getCurrentPlayer(currentPlayer).places =
                        getCurrentPlayer(currentPlayer).places + roll;
                if (getCurrentPlayer(currentPlayer).places > 11)
                    getCurrentPlayer(currentPlayer).places =
                            getCurrentPlayer(currentPlayer).places - 12;

                System.out.println(
                        players.get(currentPlayer)
                                + "'s new location is "
                                + getCurrentPlayer(currentPlayer).places);
                System.out.println("The category is " + currentCategory());
                askQuestion();
            } else {
                System.out.println(
                        players.get(currentPlayer) + " is not getting out of the penalty box");
                isGettingOutOfPenaltyBox = false;
            }

        } else {

            getCurrentPlayer(currentPlayer).places = getCurrentPlayer(currentPlayer).places + roll;
            if (getCurrentPlayer(currentPlayer).places > 11)
                getCurrentPlayer(currentPlayer).places =
                        getCurrentPlayer(currentPlayer).places - 12;

            System.out.println(
                    players.get(currentPlayer)
                            + "'s new location is "
                            + getCurrentPlayer(currentPlayer).places);
            System.out.println("The category is " + currentCategory());
            askQuestion();
        }
    }

    private void askQuestion() {
        if (currentCategory().equals("Pop")) System.out.println(popQuestions.removeFirst());
        if (currentCategory().equals("Science")) System.out.println(scienceQuestions.removeFirst());
        if (currentCategory().equals("Sports")) System.out.println(sportsQuestions.removeFirst());
        if (currentCategory().equals("Rock")) System.out.println(rockQuestions.removeFirst());
    }

    private String currentCategory() {
        if (getCurrentPlayer(currentPlayer).places == 0) return "Pop";
        if (getCurrentPlayer(currentPlayer).places == 1) return "Science";
        if (getCurrentPlayer(currentPlayer).places == 2) return "Sports";
        if (getCurrentPlayer(currentPlayer).places == 4) return "Pop";
        if (getCurrentPlayer(currentPlayer).places == 5) return "Science";
        if (getCurrentPlayer(currentPlayer).places == 6) return "Sports";
        if (getCurrentPlayer(currentPlayer).places == 8) return "Pop";
        if (getCurrentPlayer(currentPlayer).places == 9) return "Science";
        if (getCurrentPlayer(currentPlayer).places == 10) return "Sports";
        return "Rock";
    }

    public boolean wasCorrectlyAnswered() {
        if (getCurrentPlayer(currentPlayer).inPenaltyBox) {
            if (isGettingOutOfPenaltyBox) {
                System.out.println("Answer was correct!!!!");
                getCurrentPlayer(currentPlayer).purses++;
                System.out.println(
                        players.get(currentPlayer)
                                + " now has "
                                + getCurrentPlayer(currentPlayer).purses
                                + " Gold Coins.");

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
            getCurrentPlayer(currentPlayer).purses++;
            System.out.println(
                    players.get(currentPlayer)
                            + " now has "
                            + getCurrentPlayer(currentPlayer).purses
                            + " Gold Coins.");

            boolean winner = didPlayerWin();
            currentPlayer++;
            if (currentPlayer == players.size()) currentPlayer = 0;

            return winner;
        }
    }

    public boolean wrongAnswer() {
        System.out.println("Question was incorrectly answered");
        System.out.println(players.get(currentPlayer) + " was sent to the penalty box");
        getCurrentPlayer(currentPlayer).inPenaltyBox = true;

        currentPlayer++;
        if (currentPlayer == players.size()) currentPlayer = 0;
        return true;
    }

    private boolean didPlayerWin() {
        return !(getCurrentPlayer(currentPlayer).purses == 6);
    }
}
