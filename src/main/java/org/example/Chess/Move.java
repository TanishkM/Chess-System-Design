package org.example.Chess;

import org.example.Chess.Pieces.Piece;

public class Move {
    private Position from;
    private Position to;
    private Piece piece;
    private Piece capturedPiece;

    public Move(){
        piece = null;
        capturedPiece = null;
    }
    public Move(Position f, Position t, Piece p, Piece cp){
        from = f;
        to = t;
        piece = p;
        capturedPiece = cp;
    }

    public Position getFrom() {
        return from;
    }

    public void setFrom(Position from) {
        this.from = from;
    }

    public Position getTo() {
        return to;
    }

    public void setTo(Position to) {
        this.to = to;
    }

    Move(Position from, Position to) {
        this.from = from;
        this.to = to;
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public Piece getCapturedPiece() {
        return capturedPiece;
    }

    public void setCapturedPiece(Piece capturedPiece) {
        this.capturedPiece = capturedPiece;
    }

    @Override
    public String toString() {
        return "Move from " + from.toString() + " to " + to.toString();
    }
}
