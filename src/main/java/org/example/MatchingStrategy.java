package org.example;

import org.example.Chat.User;

import java.util.ArrayList;

public interface MatchingStrategy {
    User findMatch(User user, ArrayList<User> waitingUsers);
}
