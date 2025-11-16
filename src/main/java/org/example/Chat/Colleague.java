package org.example.Chat;

public abstract class Colleague {
    private ChatMediator mediator;

    public Colleague() {
    }
    public Colleague(ChatMediator mediator) {
        this.mediator = mediator;
    }

    public void setMediator(ChatMediator mediator) {
        this.mediator = mediator;
    }
    public ChatMediator getMediator() {
        return mediator;
    }
}
