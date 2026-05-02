package com.adaptionsoft.games.uglytrivia;

import java.util.*;

public class Trivia {
    List<String> categories = Arrays.asList("Pop", "Science", "Sports", "Rock");
    Map<String, LinkedList<String>> trivia = new HashMap<>();

    public Trivia() {
        for (String category : categories) {
            LinkedList<String> questions = new LinkedList<>();

            for (int i = 0; i < 50; i++) {
                questions.addLast(category + " Question " + i);
            }

            trivia.put(category, questions);
        }
    }

    public String currentCategory(int places) {
        return categories.get(places % categories.size());
    }

    public String askQuestion(int places) {
        return trivia.get(currentCategory(places)).removeFirst();
    }
}
