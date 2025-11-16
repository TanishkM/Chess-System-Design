package org.example.Chess.Pieces;

import org.example.Chess.Board;
import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.PieceType;
import org.example.Chess.Position;

import java.util.Set;

public class Queen extends Piece {
    Queen(Color c) {
        super(c, PieceType.QUEEN);
    }

    @Override
    public Set<Position> getPossibleMoves(Position currentPos, Board board) {
        Set<Position> possibleMoves = new java.util.HashSet<>();
        int[] delRow = {0, 0, 1, -1, 1, -1, 1, -1};
        int[] delCol = {1, -1, 0, 0, 1, -1, -1, 1};
        for (int i = 0; i < 8; i++) {
            for(int dis = 1;dis < 8;dis++) {
                int newRow = currentPos.getRow() + delRow[i]*dis;
                int newCol = currentPos.getCol() + delCol[i]*dis;
                Position newPos = new Position(newRow, newCol);
                Piece piece = board.getBoard()[currentPos.getRow()][currentPos.getCol()];
                if(!newPos.isValid() || board.isOccupiedBySameColor(newPos, piece.getColor())){
                    break;
                }
                possibleMoves.add(newPos);
                if(board.isOccupied(newPos)) {
                    break;
                }
            }
        }
        return possibleMoves;
    }

    @Override
    public String getSymbol() {
        return "Q";
    }
}
