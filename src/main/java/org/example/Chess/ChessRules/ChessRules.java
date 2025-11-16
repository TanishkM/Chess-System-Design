package org.example.Chess.ChessRules;

import org.example.Chess.Board;
import org.example.Chess.Enums.Color;
import org.example.Chess.Move;

public interface ChessRules {
    boolean isValidMove(Board board, Move move);
    boolean isInCheck(Board board, Color color);
    boolean isCheckmate(Board board, Color color);
    boolean isStalemate(Board board, Color color);
    boolean wouldMoveCauseCheck(Board board, Move move, Color kingColor);
}
