package org.example.Chat;

public class User extends Colleague{

    private String id;
    private String name;
    private int score;


    public User(String userId, String userName){
        super();
        this.id = userId;
        this.name = userName;
        this.score = 1000;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void incrementScore(int increment){
        this.score += increment;
    }
    public void decrementScore(int decrement){
        this.score -= decrement;
    }
    public String toString(){
        return name + " (Score: " + score + ")";
    }

    public void send(Message message){
        if(this.getMediator() != null){
            this.getMediator().sendMessage(this, message);
        }
    }
    public void receive(Message message){
        System.out.println("[ User " + this.name + "] received message from "+ message.getSenderId() +" : " + message.getContent());
    }
}
