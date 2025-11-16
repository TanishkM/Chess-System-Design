package org.example;

import org.example.Chat.Message;
import org.example.Chat.User;
import org.example.Chess.Enums.GameStatus;
import org.example.Chess.Position;

import java.util.ArrayList;
import java.util.Map;

public class GameManager {
    private static GameManager instance;
    Map<String,Match> activeMatches;
    ArrayList<User> waitingUsers;
    MatchingStrategy matchingStrategy;
    int matchCounter;

    GameManager(){
        matchingStrategy = new ScoreBasedMatching(100);
        matchCounter = 0;
        activeMatches = new java.util.HashMap<>();
        waitingUsers = new ArrayList<>();
    }


    public static GameManager getInstance(){
        if(instance == null){
            instance = new GameManager();
        }
        return instance;
    }

     public void requestMatch(User user){
        User matchUser = matchingStrategy.findMatch(user, waitingUsers);
        if(matchUser != null){
            waitingUsers.remove(matchUser);
            Match match = new Match("match-"+ (++matchCounter), user, matchUser);
            activeMatches.put(match.getMatchId(), match);

           System.out.println("Match found: " + user.getName() + " vs " + matchUser.getName());
           match.getBoard().display();

        } else {
            waitingUsers.add(user);
            System.out.println("User " + user.getId() + " added to waiting list for matching." );
        }
    }

    public void makeMove(String matchId, Position fromPos, Position toPos, User player){
        Match match = activeMatches.get(matchId);
        if(match != null){
            match.makeMove(fromPos, toPos, player);
            if(match.getStatus() == GameStatus.COMPLETED){
                activeMatches.remove(matchId);
                System.out.println("Match " + matchId + " completed and removed from active matches.");
            }
        } else {
            System.out.println("Match with ID " + matchId + " not found.");
        }
    }
    public void quitMatch(String matchId, User player){
        Match match = activeMatches.get(matchId);
        if(match != null){
            match.quitGame(player);
            activeMatches.remove(matchId);
            System.out.println("Match " + matchId + " ended due to player quit and removed from active matches.");
        } else {
            System.out.println("Match with ID " + matchId + " not found.");
        }
    }

    public void sendChatMessage(String matchId, Message message,User sender){
        Match match = activeMatches.get(matchId);
        if(match != null){
            match.sendMessage(sender, message);
        } else {
            System.out.println("Match with ID " + matchId + " not found.");
        }
    }
    public Match getMatch(String matchId){
        return activeMatches.get(matchId);
    }

    public void displayActiveMatches(){
        System.out.println("Active Matches:");
        for(Match match : activeMatches.values()){
            System.out.println("Match ID: " + match.getMatchId() + " | Players: " + match.getWhitePlayer().getName() + " vs " + match.getBlackPlayer().getName() + " | Status: " + match.getStatus());
        }

        System.out.println("Total active matches: " + activeMatches.size());
        System.out.println("Users waiting for match: " + waitingUsers.size());
    }
}
