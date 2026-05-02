package com.adaptionsoft.games.uglytrivia;

import java.util.LinkedList;

public class Questions {
    LinkedList<String> popQuestions = new LinkedList<>();
    LinkedList<String> scienceQuestions = new LinkedList<>();
    LinkedList<String> sportsQuestions = new LinkedList<>();
    LinkedList<String> rockQuestions = new LinkedList<>();

    public Questions() {
        for (int i = 0; i < 50; i++) {
            popQuestions.addLast("Pop Question " + i);
            scienceQuestions.addLast("Science Question " + i);
            sportsQuestions.addLast("Sports Question " + i);
            rockQuestions.addLast("Rock Question " + i);
        }
    }

    public String currentCategory(int places) {
        int category = places % 4;
        if (category == 0) return "Pop";
        if (category == 1) return "Science";
        if (category == 2) return "Sports";
        return "Rock";
    }

    public String askQuestion(int places) {
        String question = "";

        if (currentCategory(places).equals("Pop")) question = popQuestions.removeFirst();
        if (currentCategory(places).equals("Science")) question = scienceQuestions.removeFirst();
        if (currentCategory(places).equals("Sports")) question = sportsQuestions.removeFirst();
        if (currentCategory(places).equals("Rock")) question = rockQuestions.removeFirst();

        return question;
    }
}
