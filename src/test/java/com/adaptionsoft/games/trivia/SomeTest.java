package com.adaptionsoft.games.trivia;

import com.adaptionsoft.games.trivia.runner.GameRunner;
import com.adaptionsoft.games.uglytrivia.Game;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SomeTest {

    @Test
    public void true_is_true() {
        Game app = new Game();

//        System.out.println(app.add("Player Test"));
//        System.out.println("-----");
//        System.out.println(app.isPlayable());
//        System.out.println("-----");
//        System.out.println(app.howManyPlayers());
//        System.out.println("-----");
//        System.out.println(app.createRockQuestion(1));
//        System.out.println("-----");
//        System.out.println(app.wasCorrectlyAnswered());
//        System.out.println("-----");
//        System.out.println(app.wrongAnswer());
//        System.out.println("-----");
//        app.roll(1);
    }

    @Test
    public void true_is_true2() {
        GameRunner.main(null);
    }
}
