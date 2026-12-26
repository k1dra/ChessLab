package com.chesslab.pieces;

import java.util.List;
import java.util.ArrayList;
import com.chesslab.ChessBoard;
import com.chesslab.Move;

public class Rook extends Piece {
    public Rook(PieceColor color) {
        super(color);
    }

    @Override
    public List<Move> getPossibleMoves(ChessBoard board, int row, int column) {
        int nextRow;
        int nextColumn;
        int[] rowDirections = { -1, 1, 0, 0 };
        int[] columnDirections = { 0, 0, -1, 1 };
        ArrayList<Move> moves = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            nextRow = row + rowDirections[i];
            nextColumn = column + columnDirections[i];

            while (nextRow >= 0 && nextRow < 8 &&
                    nextColumn >= 0 && nextColumn < 8) {

                Piece nextPiece = board.getPieceAt(nextRow, nextColumn);
                if (nextPiece == null) {
                    moves.add(new Move(row, column, nextRow, nextColumn));
                    nextRow += rowDirections[i];
                    nextColumn += columnDirections[i];
                } else {
                    if (nextPiece.getColor() != getColor()) {
                        moves.add(new Move(row, column, nextRow, nextColumn));

                    }

                    break;

                }

            }
        }
        return moves;
    }
      @Override
  public  List<Move> getAttackMoves(ChessBoard board,int row ,int column){
    ArrayList<Move> moves = new ArrayList<>();
     int nextRow;
        int nextColumn;
        int[] rowDirections = { -1, 1, 0, 0 };
        int[] columnDirections = { 0, 0, -1, 1 };
        

        for (int i = 0; i < 4; i++) {
            nextRow = row + rowDirections[i];
            nextColumn = column + columnDirections[i];

            while (nextRow >= 0 && nextRow < 8 &&
                    nextColumn >= 0 && nextColumn < 8) {

                Piece nextPiece = board.getPieceAt(nextRow, nextColumn);
                if (nextPiece == null) {
                    moves.add(new Move(row, column, nextRow, nextColumn));
                    nextRow += rowDirections[i];
                    nextColumn += columnDirections[i];
                }
                else{
                   moves.add(new Move(row, column, nextRow, nextColumn));
                   break;
                }
   
  }
}
 return moves;
}
}
