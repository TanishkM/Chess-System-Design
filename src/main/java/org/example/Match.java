package org.example;

import org.example.Chat.ChatMediator;
import org.example.Chat.Message;
import org.example.Chat.User;
import org.example.Chess.Board;
import org.example.Chess.ChessRules.ChessRules;
import org.example.Chess.ChessRules.StandardChessRules;
import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.GameStatus;
import org.example.Chess.Move;
import org.example.Chess.Pieces.Piece;
import org.example.Chess.Position;

import java.util.ArrayList;

public class Match implements ChatMediator {
    private String matchId;
    private User whitePlayer;
    private User blackPlayer;
    private Board board;
    private ChessRules rules;
    private Color currentTurn;
    private GameStatus status;
    ArrayList<Move> moveHistory;
    ArrayList<Message> chatHistory;

    public Match(String matchId, User whitePlayer, User blackPlayer) {
        this.matchId = matchId;
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.board = new Board();
        this.rules = new StandardChessRules();
        this.currentTurn = Color.WHITE;
        this.status = GameStatus.IN_PROGRESS;
        this.moveHistory = new ArrayList<>();
        this.chatHistory = new ArrayList<>();
        whitePlayer.setMediator(this);
        blackPlayer.setMediator(this);

        System.out.println("Match started between " + whitePlayer.getName() + " and " + blackPlayer.getName());
    }

    public void makeMove(Position from, Position to, User player){
        if(status != GameStatus.IN_PROGRESS){
            System.out.println("Match is already over.");
            return;
        }
        Color playerColor = getPlayerColor(player);
        if(playerColor != currentTurn) {
            System.out.println("It's not your turn.");
            return;
        }
        Piece piece = board.getPiece(from);
        if(piece == null || piece.getColor() != playerColor) {
            System.out.println("Invalid piece selection.");
            return;
        }
        Move move = new Move(from, to, piece, board.getPiece(to));
        if(!rules.isValidMove(board, move)){
            System.out.println("Invalid move.");
            return;
        }
        board.movePiece(from, to);
        piece.setHasMoved(true);
        moveHistory.add(move);
        System.out.println(player.getName() + " moved " + piece.getSymbol() + " from " + from + " to " + to);
        board.display();


        Color opponentColor = (currentTurn == Color.WHITE) ? Color.BLACK : Color.WHITE;
        if(rules.isCheckmate(board, opponentColor)){
            endGame(player,"checkmate");
        }
        else if(rules.isStalemate(board,opponentColor)){
            endGame(player,"stalemate");
        }
        else{
            if(rules.isInCheck(board,opponentColor)){
                System.out.println("Check to " + (opponentColor == Color.WHITE ? "White" : "Black") + " player!");
            }
            currentTurn = opponentColor;
        }
    }
    public void quitGame(User player) {
        User opponent = (player == whitePlayer) ? blackPlayer : whitePlayer;
        endGame(opponent,"quit");
        player.decrementScore(50);
        System.out.println(player.getName() + " has quit the game.Score decremented by 50.");
    }
    public void endGame(User winner, String reason){
        status = GameStatus.COMPLETED;
        if(winner != null){
            User loser = (winner == whitePlayer) ? blackPlayer : whitePlayer;
            winner.incrementScore(30);
            loser.decrementScore(20);
            System.out.println("Game over by " + reason + ". " + winner.getName() + " wins! Score updated.");
            System.out.println("Score update : " + winner.getName() + " (" + winner.getScore() + "), " + loser.getName() + " (" + loser.getScore() + ")");
        } else {
            System.out.println("Game over by " + reason + ". It's a draw!");
        }
    }
    public Color getPlayerColor(User player){
        return player == whitePlayer ? Color.WHITE : Color.BLACK;
    }
    User getPlayerByColor(Color color){
        return color == Color.WHITE ? whitePlayer : blackPlayer;
    }
    public void sendMessage(User sender, Message message) {
        chatHistory.add(message);
        User receiver = (sender == whitePlayer) ? blackPlayer : whitePlayer;
        receiver.receive(message);
        System.out.println("Chat in match " + matchId + ": " + sender.getName() + " to " + receiver.getName() + " : " + message.getContent());
    }
    void removeUser(User user){
        quitGame(user);
    }

    public String getMatchId() {
        return matchId;
    }

    public void setMatchId(String matchId) {
        this.matchId = matchId;
    }

    public User getWhitePlayer() {
        return whitePlayer;
    }

    public void setWhitePlayer(User whitePlayer) {
        this.whitePlayer = whitePlayer;
    }

    public User getBlackPlayer() {
        return blackPlayer;
    }

    public void setBlackPlayer(User blackPlayer) {
        this.blackPlayer = blackPlayer;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public ChessRules getRules() {
        return rules;
    }

    public void setRules(ChessRules rules) {
        this.rules = rules;
    }

    public Color getCurrentTurn() {
        return currentTurn;
    }

    public void setCurrentTurn(Color currentTurn) {
        this.currentTurn = currentTurn;
    }

    public GameStatus getStatus() {
        return status;
    }

    public void setStatus(GameStatus status) {
        this.status = status;
    }

    public ArrayList<Move> getMoveHistory() {
        return moveHistory;
    }

    public void setMoveHistory(ArrayList<Move> moveHistory) {
        this.moveHistory = moveHistory;
    }

    public ArrayList<Message> getChatHistory() {
        return chatHistory;
    }

    public void setChatHistory(ArrayList<Message> chatHistory) {
        this.chatHistory = chatHistory;
    }
}
