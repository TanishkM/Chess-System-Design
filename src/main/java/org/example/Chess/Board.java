package org.example.Chess;

import org.example.Chess.Enums.Color;
import org.example.Chess.Enums.PieceType;
import org.example.Chess.Pieces.Piece;
import org.example.Chess.Pieces.PieceFactory;

import java.util.HashMap;
import java.util.HashSet;

public class Board {
    private Piece[][] board;
    HashMap<Position, Piece> piecePositions = new HashMap<>();

    public Board() {
        board = new Piece[8][8];
        initializeBoard();
    }

    public Piece[][] getBoard() {
        return board;
    }

    public void setBoard(Piece[][] board) {
        this.board = board;
    }

    public HashMap<Position, Piece> getPiecePositions() {
        return piecePositions;
    }

    public void setPiecePositions(HashMap<Position, Piece> piecePositions) {
        this.piecePositions = piecePositions;
    }

    private void initializeBoard() {
        placePiece(new Position(0, 0), PieceFactory.createPiece(PieceType.ROOK, Color.WHITE));
        placePiece(new Position(0, 1), PieceFactory.createPiece(PieceType.KNIGHT, Color.WHITE));
        placePiece(new Position(0, 2), PieceFactory.createPiece(PieceType.BISHOP, Color.WHITE));
        placePiece(new Position(0, 3), PieceFactory.createPiece(PieceType.QUEEN, Color.WHITE));
        placePiece(new Position(0, 4), PieceFactory.createPiece(PieceType.KING, Color.WHITE));
        placePiece(new Position(0, 5), PieceFactory.createPiece(PieceType.BISHOP, Color.WHITE));
        placePiece(new Position(0, 6), PieceFactory.createPiece(PieceType.KNIGHT, Color.WHITE));
        placePiece(new Position(0, 7), PieceFactory.createPiece(PieceType.ROOK, Color.WHITE));
        for (int col = 0; col < 8; col++) {
            placePiece(new Position(1, col), PieceFactory.createPiece(PieceType.PAWN, Color.WHITE));
        }

        placePiece(new Position(7, 0), PieceFactory.createPiece(PieceType.ROOK, Color.BLACK));
        placePiece(new Position(7, 1), PieceFactory.createPiece(PieceType.KNIGHT, Color.BLACK));
        placePiece(new Position(7, 2), PieceFactory.createPiece(PieceType.BISHOP, Color.BLACK));
        placePiece(new Position(7, 3), PieceFactory.createPiece(PieceType.QUEEN, Color.BLACK));
        placePiece(new Position(7, 4), PieceFactory.createPiece(PieceType.KING, Color.BLACK));
        placePiece(new Position(7, 5), PieceFactory.createPiece(PieceType.BISHOP, Color.BLACK));
        placePiece(new Position(7, 6), PieceFactory.createPiece(PieceType.KNIGHT, Color.BLACK));
        placePiece(new Position(7, 7), PieceFactory.createPiece(PieceType.ROOK, Color.BLACK));
        for (int col = 0; col < 8; col++) {
            placePiece(new Position(6, col), PieceFactory.createPiece(PieceType.PAWN, Color.BLACK));
        }
    }

    public void placePiece(Position pos, Piece piece) {
        board[pos.getRow()][pos.getCol()] = piece;
        piecePositions.put(pos, piece);
    }

    public void removePiece(Position pos) {
        board[pos.getRow()][pos.getCol()] = null;
        piecePositions.remove(pos);
    }

    public Piece getPiece(Position pos) {
        return board[pos.getRow()][pos.getCol()];
    }

    public boolean isOccupied(Position pos) {
        return getPiece(pos) != null;
    }

    public boolean isOccupiedBySameColor(Position pos, Color color) {
        Piece piece = getPiece(pos);
        return piece != null && piece.getColor() == color;
    }

    public void movePiece(Position from, Position to) {
        Piece piece = getPiece(from);
        if (piece != null) {
            Piece capturedPiece = getPiece(to);
            if (capturedPiece != null) {
                removePiece(to);
            }
            removePiece(from);
            placePiece(to, piece);
            piece.setHasMoved(true);
        }
    }

    public Position findKingPosition(Color color) {
        for (Position pos : piecePositions.keySet()) {
            Piece piece = piecePositions.get(pos);
            if (piece.getType() == PieceType.KING && piece.getColor() == color) {
                return pos;
            }
        }
        return null; // Should never happen if the king is always on the board
    }

    public HashSet<Position> getAllPieceOfColor(Color color) {
        HashSet<Position> positions = new HashSet<>();
        for (Position pos : piecePositions.keySet()) {
            Piece piece = piecePositions.get(pos);
            if (piece.getColor() == color) {
                positions.add(pos);
            }
        }
        return positions;
    }

    public void display() {
        // Print file labels across the top
        StringBuilder sb = new StringBuilder();
        String filesHeader = "   ";
        for (char f = 'a'; f <= 'h'; f++) {
            filesHeader += "  " + f + " ";
        }
        sb.append(filesHeader).append('\n');

        int cellWidth = 3; // inner width for each square
        String horiz = "═".repeat(cellWidth);

        // Top border
        sb.append("  ╔");
        for (int c = 0; c < 7; c++) sb.append(horiz).append("╦");
        sb.append(horiz).append("╗\n");

        // Rows (print rank 8 at top down to 1)
        for (int row = 7; row >= 0; row--) {
            // Content line
            sb.append(String.format("%d ║", row + 1));
            for (int col = 0; col < 8; col++) {
                Position p = new Position(row, col);
                Piece piece = getPiece(p);
                String cell;
                if (piece == null) {
                    cell = "."; // empty square marker
                } else {
                    cell = piece.toString(); // e.g. "WP" or "BK"
                }
                // center the cell content in cellWidth characters
                int padTotal = cellWidth - cell.length();
                int padLeft = padTotal / 2;
                int padRight = padTotal - padLeft;
                for (int i = 0; i < padLeft; i++) sb.append(' ');
                sb.append(cell);
                for (int i = 0; i < padRight; i++) sb.append(' ');
                sb.append('║');
            }
            sb.append(" ").append(row + 1).append('\n');

            // Separator between ranks
            if (row > 0) {
                sb.append("  ╠");
                for (int c = 0; c < 7; c++) sb.append(horiz).append("╬");
                sb.append(horiz).append("╣\n");
            }
        }

        // Bottom border
        sb.append("  ╚");
        for (int c = 0; c < 7; c++) sb.append(horiz).append("╩");
        sb.append(horiz).append("╝\n");

        // Files label again
        sb.append(filesHeader).append('\n');

        System.out.println(sb.toString());
    }
}
