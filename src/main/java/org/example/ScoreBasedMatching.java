package org.example;

import org.example.Chat.User;

import java.util.ArrayList;
import java.util.Objects;

public class ScoreBasedMatching implements MatchingStrategy{
    private int scoreTolerance;

    public ScoreBasedMatching(int scoreTolerance) {
        this.scoreTolerance = scoreTolerance;
    }
    @Override
    public User findMatch(User user, ArrayList<User> waitingUsers) {
        User bestMatch = null;
        int bestScoreDiff = Integer.MAX_VALUE;
        for(User waitingUser : waitingUsers) {
            if(!Objects.equals(waitingUser.getId(), user.getId())) {
                int scoreDiff = Math.abs(user.getScore() - waitingUser.getScore());
                if (scoreDiff <= scoreTolerance && scoreDiff < bestScoreDiff) {
                    bestScoreDiff = scoreDiff;
                    bestMatch = waitingUser;
                }
            }
        }
        return bestMatch;
    }
}
