package org.example.Chess.Pieces;

import org.example.Chess.Board;
import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.PieceType;
import org.example.Chess.Position;

import java.util.Set;

public abstract class Piece {
    private Color color;
    private PieceType type;
    private boolean hasMoved;

    Piece(Color c, PieceType t) {
        color = c;
        type = t;
        hasMoved = false;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public PieceType getType() {
        return type;
    }

    public void setType(PieceType type) {
        this.type = type;
    }

    public boolean isHasMoved() {
        return hasMoved;
    }

    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }

    public abstract Set<Position> getPossibleMoves(Position currentPos, Board board);
    public abstract String getSymbol();
    @Override
    public String toString(){
        String colorStr = (color == Color.WHITE) ? "W" : "B";
        return colorStr + getSymbol();
    }
}
