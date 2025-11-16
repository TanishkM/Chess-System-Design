package org.example.Chess;

import java.util.Objects;

public class Position {
    private int row;
    private int col;

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    Position(){
        this(0,0);
    }
    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }
    public boolean isValid(){
        return row >=0 && row <8 && col >=0 && col <8;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position other = (Position) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    public int compareTo(Position other) {
        if (this.row != other.row) return Integer.compare(this.row, other.row);
        return Integer.compare(this.col, other.col);
    }

    @Override
    public String toString(){
        return "(" + row + "," + col + ")";
    }
    String toChessNotation(){
        char file = (char) ('a' + col);
        int rank = row + 1;
        return "" + file + rank;
    }
}
