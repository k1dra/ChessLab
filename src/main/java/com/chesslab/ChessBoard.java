package com.chesslab;

import java.util.List;
import java.util.ArrayList;
import com.chesslab.pieces.Piece;
import com.chesslab.pieces.Rook;
import com.chesslab.pieces.Knight;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.Queen;
import com.chesslab.pieces.King;
import com.chesslab.pieces.Pawn;
import com.chesslab.pieces.PieceColor;

public class ChessBoard {
  private Piece[][] board = new Piece[8][8];

  public ChessBoard() {

  }

  public static ChessBoard createStandardBoard() {
    ChessBoard board = new ChessBoard();
    // white Pieces
    Piece[] whiteBackRank = {
        new Rook(PieceColor.WHITE),
        new Knight(PieceColor.WHITE),
        new Bishop(PieceColor.WHITE),
        new Queen(PieceColor.WHITE),
        new King(PieceColor.WHITE),
        new Bishop(PieceColor.WHITE),
        new Knight(PieceColor.WHITE),
        new Rook(PieceColor.WHITE),

    };

    for (int column = 0; column < 8; column++) {
      board.placePiece(whiteBackRank[column], 0, column);
    }
    for (int column = 0; column < 8; column++) {
      board.placePiece(new Pawn(PieceColor.WHITE), 1, column);
    }
    // Black Pieces
    Piece[] blackBackRank = {
        new Rook(PieceColor.BLACK),
        new Knight(PieceColor.BLACK),
        new Bishop(PieceColor.BLACK),
        new Queen(PieceColor.BLACK),
        new King(PieceColor.BLACK),
        new Bishop(PieceColor.BLACK),
        new Knight(PieceColor.BLACK),
        new Rook(PieceColor.BLACK),
    };
    for (int column = 0; column < 8; column++) {
      board.placePiece(blackBackRank[column], 7, column);
    }
    for (int column = 0; column < 8; column++) {
      board.placePiece(new Pawn(PieceColor.BLACK), 6, column);
    }

    return board;
  }

  public Piece getPieceAt(int row, int column) {
    if (row < 0 || row > 7 ||
        column < 0 || column > 7) {
      throw new IndexOutOfBoundsException("Invalid coordinates");
    }
    return board[row][column];
  }

  public void movePiece(Move move) {
    if (move == null) {
      throw new IllegalArgumentException("move can't be null ");
    }
    int startRow = move.getStartRow();
    int startColumn = move.getStartColumn();
    int endColumn = move.getEndColumn();
    int endRow = move.getEndRow();

    Piece movingPiece = getPieceAt(startRow, startColumn);

    if (movingPiece == null) {
      throw new IllegalStateException("No piece at starting position");
    }

    Piece destinationPiece = getPieceAt(endRow, endColumn);

    if (destinationPiece != null && movingPiece.getColor() == destinationPiece.getColor()) {
      throw new IllegalStateException("Can't capture your own Piece");
    }

    board[endRow][endColumn] = movingPiece;
    board[startRow][startColumn] = null;

  }

  public void placePiece(Piece piece, int row, int column) {

    if (piece == null) {
      throw new IllegalArgumentException("Piece can't be Null");
    }

    if (row < 0 || row > 7 ||
        column < 0 || column > 7) {
      throw new IndexOutOfBoundsException("Invalid coordinates");
    }

    for (int i = 0; i < 8; i++) {
      for (int j = 0; j < 8; j++) {
        if (piece == board[i][j]) {
          throw new IllegalStateException("Piece is already on the board");
        }
      }
    }

    Piece destinationPiece = getPieceAt(row, column);
    if (destinationPiece != null) {
      throw new IllegalStateException("The square is already occupied");
    }
    board[row][column] = piece;
  }

  public List<Move> getPossibleMoves(int row, int column) {

    List<Move> moves = new ArrayList<>();
    Piece piece = getPieceAt(row, column);
    if (piece == null) {
      return moves;
    }

    return piece.getPossibleMoves(this, row, column);
  }

  public boolean isSquareAttacked(int row, int column, PieceColor attackColor) {
    if (row < 0 || row > 7 || column < 0 || column > 7) {
      throw new IndexOutOfBoundsException("Out of the board");
    }
    if (attackColor == null) {
      throw new IllegalArgumentException("The PieceColor can't be empty");
    }

    for (int i = 0; i < 8; i++) {
      for (int j = 0; j < 8; j++) {
        Piece piece = getPieceAt(i, j);
        if (piece != null && piece.getColor() == attackColor) {
          List<Move> attacks = piece.getAttackMoves(this, i, j);
          for (Move move : attacks) {
            if (move.getEndRow() == row && move.getEndColumn() == column) {
              return true;
            }
          }
        }
      }

    }
    return false;
  }

  public boolean isKingInCheck(PieceColor kingColor) {
    if (kingColor == null) {
      throw new IllegalArgumentException("Invalid king color");
    }
    boolean kingFound = false;
    for (int i = 0; i < 8; i++) {
      for (int j = 0; j < 8; j++) {
        Piece piece = getPieceAt(i, j);
        if (piece instanceof King && piece.getColor() == kingColor) {
          PieceColor attackColor;
          if (kingColor == PieceColor.WHITE) {
            attackColor = PieceColor.BLACK;
          } else {
            attackColor = PieceColor.WHITE;
          }

          if (isSquareAttacked(i, j, attackColor)) {
            return true;
          }
          kingFound = true;
        }

      }
    }
    if (!kingFound) {
      throw new IllegalStateException("The king is not found ");
    }
    return false;

  }
 public MoveUndoInfo makeTemporaryMove(Move move){
  
  if(move ==null){
    throw new IllegalArgumentException("Invalid move");
  }

  Piece movingPiece =getPieceAt(move.getStartRow(),move.getStartColumn());
  
  if(movingPiece==null){
    throw new IllegalStateException("The moving piece can't be null");
  }
  Piece destinationPiece = getPieceAt(move.getEndRow(),move.getEndColumn());
 if(destinationPiece !=null && destinationPiece.getColor() ==movingPiece.getColor()){
  throw new IllegalStateException("can't capture A friendly Piece");
 }
 MoveUndoInfo tempMove  = new MoveUndoInfo(movingPiece,destinationPiece,move.getStartRow(),move.getStartColumn(),move.getEndRow(),move.getEndColumn());
 
  
   board[move.getEndRow()][move.getEndColumn()] = movingPiece;
   board[move.getStartRow()][move.getStartColumn()]= null;
   return tempMove;


 }
 public void undoTemporaryMove(MoveUndoInfo undoInfo){
  if(undoInfo == null){
    throw new IllegalArgumentException("Invalid undo information");
  }
  Piece movingPiece = undoInfo.getMovingPiece();
  Piece capturedPiece = undoInfo.getCapturedPiece();
  int startRow =undoInfo.getStartRow();
  int startColumn = undoInfo.getStartColumn();
  int endRow = undoInfo.getEndRow();
  int endColumn = undoInfo.getEndColumn();
  board[startRow][startColumn] = movingPiece;
  board[endRow][endColumn] = capturedPiece;

 


 }
  
}
