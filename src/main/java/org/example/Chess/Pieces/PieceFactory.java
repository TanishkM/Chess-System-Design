package org.example.Chess.Pieces;

import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.PieceType;

public class PieceFactory {
    public static Piece createPiece(PieceType type, Color color){
        return switch (type) {
            case KING -> new King(color);
            case QUEEN -> new Queen(color);
            case ROOK -> new Rook(color);
            case BISHOP -> new Bishop(color);
            case KNIGHT -> new Knight(color);
            case PAWN -> new Pawn(color);
        };
    }
}
