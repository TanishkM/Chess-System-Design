package org.example.Chess.Pieces;

import org.example.Chess.Board;
import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.PieceType;
import org.example.Chess.Position;

import java.util.Set;

public class King extends Piece {
    King(Color c) {
        super(c, PieceType.KING);
    }

    @Override
    public Set<Position> getPossibleMoves(Position currentPos, Board board) {
        Set<Position> possibleMoves = new java.util.HashSet<>();
        int[] delRow = {0, 0, 1, -1, 1, -1, 1, -1};
        int[] delCol = {1, -1, 0, 0, 1, -1, -1, 1};
        for (int i = 0; i < 8; i++) {
            int newRow = currentPos.getRow() + delRow[i];
            int newCol = currentPos.getCol() + delCol[i];
            Position newPos = new Position(newRow, newCol);
            Piece piece = board.getBoard()[currentPos.getRow()][currentPos.getCol()];
            if (newPos.isValid() && !board.isOccupiedBySameColor(newPos, piece.getColor())) {
                possibleMoves.add(newPos);
            }
        }
        return possibleMoves;
    }

    @Override
    public String getSymbol() {
        return "K";
    }
}
