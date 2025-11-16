package org.example;

import org.example.Chat.Message;
import org.example.Chat.User;
import org.example.Chess.Position;

public class ChessDemo {
    public static void scholarsMate(){
        System.out.println("Sholar's Mate Demo:");
        User aditya = new User("DEMO1", "Aditya");
        User rohit = new User("DEMO2", "Rohit");

        Match demoMatch = new Match("DEMO_MATCH",aditya, rohit);
        demoMatch.getBoard().display();

        System.out.println("1.White e2 e4");
        demoMatch.makeMove(new Position(1,4), new Position(3,4), aditya);

        System.out.println("1.Black e7 e5");
        demoMatch.makeMove(new Position(6,4), new Position(4,4), rohit);

        System.out.println("2.White Qd1 h5");
        demoMatch.makeMove(new Position(0,3), new Position(4,7), aditya);

        System.out.println("2.Black Nb8 c6");
        demoMatch.makeMove(new Position(7,1), new Position(5,2), rohit);

        System.out.println("3.White Bf1 c4");
        demoMatch.makeMove(new Position(0,5), new Position(3,2), aditya);

        System.out.println("3.Black Ng8 f6");
        demoMatch.makeMove(new Position(7,6), new Position(5,5), rohit);

        System.out.println("4.White Qh5 f7");
        demoMatch.makeMove(new Position(4,7), new Position(6,5), aditya);


        if(demoMatch.getStatus() != org.example.Chess.Enums.GameStatus.COMPLETED) {
            System.out.println("Demo failed to end in checkmate.");
        }

        System.out.println("Testing chat functionality");

        aditya.send(new Message(aditya.getId(),"Good game Rohit!"));
        rohit.send(new Message(rohit.getId(),"Well played Aditya!"));
    }
}
