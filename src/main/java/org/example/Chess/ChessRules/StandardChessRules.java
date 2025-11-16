package org.example.Chess.ChessRules;

import org.example.Chess.Board;
import org.example.Chess.Enums.Color;
import org.example.Chess.Move;
import org.example.Chess.Pieces.Piece;
import org.example.Chess.Position;

import java.util.Set;

public class StandardChessRules implements ChessRules {
    @Override
    public boolean isValidMove(Board board, Move move) {
        Piece piece = move.getPiece();
        Set<Position> validMoves = piece.getPossibleMoves(move.getFrom(), board);

        boolean isValidDestination = validMoves.contains(move.getTo());
        if (!isValidDestination) {
            return false;
        }

        return !wouldMoveCauseCheck(board, move, piece.getColor());
    }

    @Override
    public boolean isInCheck(Board board, Color color) {
        Position kingPosition = board.findKingPosition(color);
        Color opponenetColor = (color == Color.WHITE) ? Color.BLACK : Color.WHITE;
        Set<Position> opponentPositions = board.getAllPieceOfColor(opponenetColor);
        for (Position pos : opponentPositions) {
            Piece opponentPiece = board.getPiece(pos);
            Set<Position> moves = opponentPiece.getPossibleMoves(pos, board);
            if (moves.contains(kingPosition)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isCheckmate(Board board, Color color) {
        if(!isInCheck(board, color)){
            return false;
        }
        Set<Position> playerPositions = board.getAllPieceOfColor(color);
        for(Position pos : playerPositions){
            Piece piece = board.getPiece(pos);
            Set<Position> moves = piece.getPossibleMoves(pos, board);
            for(Position toPos : moves){
                Move move = new Move(pos, toPos, piece, board.getPiece(toPos));
                if(isValidMove(board,move)){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isStalemate(Board board, Color color) {
        if(isInCheck(board, color)){
            return false;
        }
        Set<Position> playerPositions = board.getAllPieceOfColor(color);
        for(Position pos : playerPositions){
            Piece piece = board.getPiece(pos);
            Set<Position> moves = piece.getPossibleMoves(pos, board);
            for(Position toPos : moves){
                Move move = new Move(pos, toPos, piece, board.getPiece(toPos));
                if(isValidMove(board,move)){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean wouldMoveCauseCheck(Board board, Move move, Color kingColor) {
        Piece movingPiece = board.getPiece(move.getFrom());
        Piece capturedPiece = board.getPiece(move.getTo());



        if(capturedPiece != null){
            // temporarily remove captured piece
            board.removePiece(move.getTo());
        }
        // make the move
        board.removePiece(move.getFrom());
        board.placePiece(move.getTo(), movingPiece);

        boolean inCheck = isInCheck(board, kingColor);
        board.removePiece(move.getTo());
        board.placePiece(move.getFrom(), movingPiece);
        if(capturedPiece != null){
            board.placePiece(move.getTo(), capturedPiece);
        }
        return inCheck;
    }
}
