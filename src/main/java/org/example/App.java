package org.example;

import org.example.Chat.User;

public class App {
    public static void main(String[] args) {
        ChessDemo.scholarsMate();
        System.out.println("Testing Game manager functionality");

        GameManager gm = GameManager.getInstance();
        User saurav = new User("USER_1", "Saurav");
        User manish = new User("USER_2", "Manish");
        User abhishek = new User("USER_3", "Abhishek");


        System.out.println("Users created:");
        System.out.println(saurav);
        System.out.println(manish);
        System.out.println(abhishek);

        gm.requestMatch(saurav);
        gm.requestMatch(manish);

        gm.requestMatch(abhishek);

        gm.displayActiveMatches();

    }
}
