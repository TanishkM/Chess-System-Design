package org.example.Chess.Pieces;

import org.example.Chess.Board;
import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.PieceType;
import org.example.Chess.Position;

import java.util.Set;

public class Pawn extends Piece {
    Pawn(Color c) {
        super(c, PieceType.PAWN);
    }

    @Override
    public Set<Position> getPossibleMoves(Position currentPos, Board board) {
        Set<Position> possibleMoves = new java.util.HashSet<>();
        int direction = this.getColor() == Color.WHITE ? 1 : -1;

        // Move forward
        Position oneStep = new Position(currentPos.getRow() + direction, currentPos.getCol());
        if (oneStep.isValid() && !board.isOccupied(oneStep)) {
            possibleMoves.add(oneStep);
            // Move two steps from starting position
            if (!isHasMoved()) {
                Position twoStep = new Position(currentPos.getRow() + 2 * direction, currentPos.getCol());
                if (twoStep.isValid() && !board.isOccupied(twoStep)) {
                    possibleMoves.add(twoStep);
                }
            }
        }

        Position leftCapture = new Position(currentPos.getRow() + direction, currentPos.getCol() - 1);
        Position rightCapture = new Position(currentPos.getRow() + direction, currentPos.getCol() + 1);


        if(leftCapture.isValid() && !board.isOccupiedBySameColor(leftCapture, this.getColor())) {
            possibleMoves.add(leftCapture);
        }
        if(rightCapture.isValid() && !board.isOccupiedBySameColor(rightCapture, this.getColor())) {
            possibleMoves.add(rightCapture);
        }
        return possibleMoves;
    }

    @Override
    public String getSymbol() {
        return "P";
    }
}
