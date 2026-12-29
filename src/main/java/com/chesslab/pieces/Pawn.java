package com.chesslab.pieces;

import java.util.ArrayList;
import java.util.List;

import com.chesslab.ChessBoard;
import com.chesslab.Move;

public class Pawn extends Piece {
  public Pawn(PieceColor color) {
    super(color);
  }

  @Override
  public List<Move> getPossibleMoves(ChessBoard board, int row, int column) {
    ArrayList<Move> moves = new ArrayList<>();
    int directions;
    int nextRow;
    int nextColumn;

    if (getColor() == PieceColor.WHITE) {
      directions = 1;
    } else {
      directions = -1;
    }

    nextRow = row + directions;
    nextColumn = column;

    if (nextRow >= 0 && nextRow < 8 && column >= 0 && column < 8) {

      Piece nextPiece = board.getPieceAt(nextRow, nextColumn);

      if (nextPiece == null) {
        moves.add(new Move(row, column, nextRow, nextColumn));

        if ((getColor() == PieceColor.WHITE && row == 1) ||
            (getColor() == PieceColor.BLACK && row == 6)) {

          if (board.getPieceAt(row + 2 * directions, column) == null) {
            moves.add(new Move(row, column, row + 2 * directions, column));
          }
        }

      }
      if (column - 1 >= 0) {
        Piece left = board.getPieceAt(row + directions, column - 1);
        if (left != null && left.getColor() != getColor()) {

          moves.add(new Move(row, column, row + directions, column - 1));

        }
        
      }
      if (column + 1 < 8) {
        Piece right = board.getPieceAt(row + directions, column + 1);
        if (right != null && right.getColor() != getColor()) {

          moves.add(new Move(row, column, row + directions, column + 1));
        }
      }
     
     Move move = board.getEnpassantMove(row, column);
     if(move!=null){
         moves.add(move);
      }


    }

    return moves;
  }

  @Override
  public List<Move> getAttackMoves(ChessBoard board, int row, int column) {
    ArrayList<Move> moves = new ArrayList<>();
    int directions;
    int nextRow;

    if (getColor() == PieceColor.WHITE) {
      directions = 1;
    } else {
      directions = -1;
    }

    nextRow = row + directions;
    if (nextRow >= 0 && nextRow < 8) {

      if (column - 1 >= 0) {

        moves.add(new Move(row, column, row + directions, column - 1));

      }
      if (column + 1 < 8) {

        moves.add(new Move(row, column, row + directions, column + 1));

      }
    }

    return moves;
  }
}
