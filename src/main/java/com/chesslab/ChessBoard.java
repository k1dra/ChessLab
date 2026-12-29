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

  private boolean whiteKingSide = true;
  private boolean whiteQueenSide = true;
  private boolean blackKingSide = true;
  private boolean blackQueenSide = true;

  private Move lastMove;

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
    Piece capturedPiece;
    int capturedRow;
    int capturedColumn;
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

    if (movingPiece instanceof King) {
      if (movingPiece.getColor() == PieceColor.WHITE) {
        whiteKingSide = false;
        whiteQueenSide = false;
      } else {
        blackKingSide = false;
        blackQueenSide = false;
      }

    }
    if (movingPiece instanceof Rook) {
      if (movingPiece.getColor() == PieceColor.WHITE) {

        if (move.getStartRow() == 0 && move.getStartColumn() == 0) {
          whiteQueenSide = false;
        }

        else if (move.getStartRow() == 0 && move.getStartColumn() == 7) {
          whiteKingSide = false;
        }

      }

      else {

        if (move.getStartRow() == 7 && move.getStartColumn() == 0) {
          blackQueenSide = false;
        } else if (move.getStartRow() == 7 && move.getStartColumn() == 7) {
          blackKingSide = false;
        }
      }

    }

    if (destinationPiece instanceof Rook) {
      if (destinationPiece.getColor() == PieceColor.WHITE) {
        if (move.getEndRow() == 0 && move.getEndColumn() == 0) {
          whiteQueenSide = false;
        } else if (move.getEndRow() == 0 && move.getEndColumn() == 7) {
          whiteKingSide = false;
        }
      } else {
        if (move.getEndRow() == 7 && move.getEndColumn() == 7) {
          blackKingSide = false;
        } else if (move.getEndRow() == 7 && move.getEndColumn() == 0) {
          blackQueenSide = false;
        }
      }

    }
    if (isEnPassantCapture(move)) {

      capturedColumn = move.getEndColumn();
      capturedRow = move.getStartRow();
      capturedPiece = getPieceAt(capturedRow, capturedColumn);

    } else {
      capturedPiece = destinationPiece;
      capturedRow = endRow;
      capturedColumn = endColumn;
    }

    if (capturedPiece != null) {
      board[capturedRow][capturedColumn] = null;
    }
     board[endRow][endColumn] = movingPiece;
    board[startRow][startColumn] = null;
    lastMove = move;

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

  public MoveUndoInfo makeTemporaryMove(Move move) {
   Piece capturedPiece;
   int capturedRow;
   int capturedColumn;
    if (move == null) {
      throw new IllegalArgumentException("Invalid move");
    }

    Piece movingPiece = getPieceAt(move.getStartRow(), move.getStartColumn());

    if (movingPiece == null) {
      throw new IllegalStateException("The moving piece can't be null");
    }
    Piece destinationPiece = getPieceAt(move.getEndRow(), move.getEndColumn());
    if (destinationPiece != null && destinationPiece.getColor() == movingPiece.getColor()) {
      throw new IllegalStateException("can't capture A friendly Piece");
    }
    if(isEnPassantCapture(move)){
      capturedRow = move.getStartRow();
      capturedColumn = move.getEndColumn();
      capturedPiece = getPieceAt(capturedRow,capturedColumn);
      
    }
    else{
      capturedPiece = destinationPiece;
       capturedRow = move.getEndRow();
       capturedColumn = move.getEndColumn();
    }

    MoveUndoInfo tempMove = new MoveUndoInfo(movingPiece, capturedPiece,capturedRow,capturedColumn ,move.getStartRow(), move.getStartColumn(),
        move.getEndRow(), move.getEndColumn(), whiteKingSide, whiteQueenSide, blackKingSide, blackQueenSide,lastMove);

    if (movingPiece instanceof King) {
      if (movingPiece.getColor() == PieceColor.WHITE) {
        whiteKingSide = false;
        whiteQueenSide = false;
      } else {
        blackKingSide = false;
        blackQueenSide = false;
      }

    }
    if (movingPiece instanceof Rook) {
      if (movingPiece.getColor() == PieceColor.WHITE) {

        if (move.getStartRow() == 0 && move.getStartColumn() == 0) {
          whiteQueenSide = false;
        }

        else if (move.getStartRow() == 0 && move.getStartColumn() == 7) {
          whiteKingSide = false;
        }

      }

      else {

        if (move.getStartRow() == 7 && move.getStartColumn() == 0) {
          blackQueenSide = false;
        } else if (move.getStartRow() == 7 && move.getStartColumn() == 7) {
          blackKingSide = false;
        }
      }

    }

    if (destinationPiece instanceof Rook) {
      if (destinationPiece.getColor() == PieceColor.WHITE) {
        if (move.getEndRow() == 0 && move.getEndColumn() == 0) {
          whiteQueenSide = false;
        } else if (move.getEndRow() == 0 && move.getEndColumn() == 7) {
          whiteKingSide = false;
        }
      } else {
        if (move.getEndRow() == 7 && move.getEndColumn() == 7) {
          blackKingSide = false;
        } else if (move.getEndRow() == 7 && move.getEndColumn() == 0) {
          blackQueenSide = false;
        }
      }

    }
    if(capturedPiece!=null){
      board[capturedRow][capturedColumn] = null;
    }


    board[move.getEndRow()][move.getEndColumn()] = movingPiece;
    board[move.getStartRow()][move.getStartColumn()] = null;
    lastMove = move;
    return tempMove;

  }

  public void undoTemporaryMove(MoveUndoInfo undoInfo) {
    if (undoInfo == null) {
      throw new IllegalArgumentException("Invalid undo information");
    }
    Piece movingPiece = undoInfo.getMovingPiece();
    Piece capturedPiece = undoInfo.getCapturedPiece();
    int startRow = undoInfo.getStartRow();
    int startColumn = undoInfo.getStartColumn();
    int endRow = undoInfo.getEndRow();
    int endColumn = undoInfo.getEndColumn();
    int capturedRow = undoInfo.getCapturedRow();
    int capturedColumn = undoInfo.getCapturedColumn();
        
    
    board[endRow][endColumn]=null;
    board[startRow][startColumn] = movingPiece;
    board[capturedRow][capturedColumn] = capturedPiece;
   
    whiteKingSide = undoInfo.getWhiteKingSide();
    whiteQueenSide = undoInfo.getWhiteQueenSide();
    blackKingSide = undoInfo.getBlackKingSide();
    blackQueenSide = undoInfo.getBlackQueenSide();
 
    lastMove = undoInfo.getPreviousLastMove();
  }

  public boolean isMoveLegal(Move move) {
    MoveUndoInfo undoInfo = makeTemporaryMove(move);
    Piece piece = undoInfo.getMovingPiece();

    try {
      if (isKingInCheck(piece.getColor())) {

        return false;
      }

    } finally {
      undoTemporaryMove(undoInfo);
    }

    return true;
  }

  public List<Move> getLegalMoves(int row, int column) {
    List<Move> moves = new ArrayList<>();
    if (row < 0 || row > 7 || column < 0 || column > 7) {
      throw new IndexOutOfBoundsException("THe coordinates are out of the board");
    }

    for (Move move : getPossibleMoves(row, column)) {
      if (isMoveLegal(move)) {
        moves.add(move);
      }
    }
    return moves;
  }

  public boolean canCastleKingSide(PieceColor color) {
    if (color == null) {
      throw new IllegalArgumentException("The color is empty");
    }

    Piece whiteRook = getPieceAt(0, 7);
    Piece whiteKing = getPieceAt(0, 4);
    Piece blackRook = getPieceAt(7, 7);
    Piece blackKing = getPieceAt(7, 4);
    if (color == PieceColor.WHITE) {
      if (!(whiteKingSide) ||
          !(whiteKing instanceof King) ||
          whiteKing.getColor() != PieceColor.WHITE ||
          !(whiteRook instanceof Rook) ||
          whiteRook.getColor() != PieceColor.WHITE) {
        return false;
      }
      if (getPieceAt(0, 5) != null || getPieceAt(0, 6) != null) {
        return false;
      }

      if (isKingInCheck(color) ||
          isSquareAttacked(0, 5, PieceColor.BLACK) ||
          isSquareAttacked(0, 6, PieceColor.BLACK)) {
        return false;
      }

    } else {
      if (!(blackKingSide) ||
          !(blackKing instanceof King) ||
          blackKing.getColor() != PieceColor.BLACK ||
          !(blackRook instanceof Rook) ||
          blackRook.getColor() != PieceColor.BLACK) {
        return false;
      }
      if (getPieceAt(7, 5) != null || getPieceAt(7, 6) != null) {
        return false;
      }

      if (isKingInCheck(color) ||
          isSquareAttacked(7, 5, PieceColor.WHITE) ||
          isSquareAttacked(7, 6, PieceColor.WHITE)) {
        return false;
      }
    }

    return true;
  }

  public boolean canCastleQueenSide(PieceColor color) {

    if (color == null) {
      throw new IllegalArgumentException("The color can't be empty");
    }

    if (color == PieceColor.WHITE) {
      if (!(whiteQueenSide) ||
          !(getPieceAt(0, 4) instanceof King) ||
          getPieceAt(0, 4).getColor() != PieceColor.WHITE ||
          !(getPieceAt(0, 0) instanceof Rook) ||
          getPieceAt(0, 0).getColor() != PieceColor.WHITE) {
        return false;
      }
      if (getPieceAt(0, 3) != null ||
          getPieceAt(0, 2) != null ||
          getPieceAt(0, 1) != null) {
        return false;
      }
      if (isKingInCheck(color) ||
          isSquareAttacked(0, 3, PieceColor.BLACK) ||
          isSquareAttacked(0, 2, PieceColor.BLACK)) {
        return false;
      }

    } else {
      if (!(blackQueenSide) ||
          !(getPieceAt(7, 4) instanceof King) ||
          getPieceAt(7, 4).getColor() != PieceColor.BLACK ||
          !(getPieceAt(7, 0) instanceof Rook) ||
          getPieceAt(7, 0).getColor() != PieceColor.BLACK) {
        return false;
      }
      if (getPieceAt(7, 3) != null ||
          getPieceAt(7, 2) != null ||
          getPieceAt(7, 1) != null) {
        return false;
      }
      if (isKingInCheck(color) ||
          isSquareAttacked(7, 3, PieceColor.WHITE) ||
          isSquareAttacked(7, 2, PieceColor.WHITE)) {
        return false;
      }
    }
    return true;

  }

  public void castle(PieceColor color, boolean kingSide) {

    int row;
    int kingDestinationColumn;
    int rookDestinationColumn;
    Piece king;
    Piece rook;
    if (color == null) {
      throw new IllegalArgumentException("The color can't be empty");
    }
    if (kingSide) {
      if (canCastleKingSide(color)) {
        if (color == PieceColor.WHITE) {

          king = getPieceAt(0, 4);
          rook = getPieceAt(0, 7);
          row = 0;
          kingDestinationColumn = 6;
          rookDestinationColumn = 5;
          board[row][kingDestinationColumn] = king;
          board[row][rookDestinationColumn] = rook;
          board[row][4] = null;
          board[row][7] = null;

          whiteKingSide = false;
          whiteQueenSide = false;
        } else {
          king = getPieceAt(7, 4);
          rook = getPieceAt(7, 7);
          row = 7;
          kingDestinationColumn = 6;
          rookDestinationColumn = 5;

          board[row][kingDestinationColumn] = king;
          board[row][rookDestinationColumn] = rook;

          board[row][4] = null;
          board[row][7] = null;

          blackKingSide = false;
          blackQueenSide = false;
        }

      } else {
        throw new IllegalStateException("Can't castle King side");
      }
    } else {
      if (canCastleQueenSide(color)) {
        if (color == PieceColor.WHITE) {
          king = getPieceAt(0, 4);
          rook = getPieceAt(0, 0);
          row = 0;
          kingDestinationColumn = 2;
          rookDestinationColumn = 3;
          board[row][kingDestinationColumn] = king;
          board[row][rookDestinationColumn] = rook;

          board[row][4] = null;
          board[row][0] = null;

          whiteKingSide = false;
          whiteQueenSide = false;
        } else {
          king = getPieceAt(7, 4);
          rook = getPieceAt(7, 0);
          row = 7;
          kingDestinationColumn = 2;
          rookDestinationColumn = 3;
          board[row][kingDestinationColumn] = king;
          board[row][rookDestinationColumn] = rook;

          board[row][4] = null;
          board[row][0] = null;

          blackKingSide = false;
          blackQueenSide = false;
        }
      } else {
        throw new IllegalStateException("Can't castle Queen side");
      }
    }
  }

  public boolean wasLastMoveDoublePawnPush() {
    if (lastMove == null) {
      return false;
    }

    Piece lastMovedPiece = getPieceAt(lastMove.getEndRow(), lastMove.getEndColumn());
    if (lastMovedPiece instanceof Pawn) {
      if (lastMovedPiece.getColor() == PieceColor.WHITE) {
        if (lastMove.getStartRow() == 1 && lastMove.getEndRow() == 3) {
          return true;
        }

      } else {
        if (lastMove.getStartRow() == 6 && lastMove.getEndRow() == 4) {

          return true;

        }
      }
    }

    return false;
  }

  public boolean isPawnAdjacentToLastMovedPawn(int row, int column) {
    if (lastMove == null) {
      return false;
    }

    if (lastMove.getEndRow() == row &&
        Math.abs(lastMove.getEndColumn() - column) == 1) {
      return true;
    }
    return false;
  }

  public Move getEnpassantMove(int row, int column) {
    if (!wasLastMoveDoublePawnPush()) {
      return null;
    }
    int currentColumn = lastMove.getEndColumn();
    int currentRow = lastMove.getEndRow();
    Piece pawn = getPieceAt(row, column);
    Piece enemyPawn = getPieceAt(currentRow, currentColumn);

    int destinationRow;
    if (pawn == null || enemyPawn == null) {
      throw new IllegalStateException("There is no Piece on the desired square ");
    }

    if (pawn.getColor() == enemyPawn.getColor()) {
      return null;
    }

    if (pawn.getColor() == PieceColor.WHITE) {
      if (row == 4 && isPawnAdjacentToLastMovedPawn(row, column)) {
        destinationRow = row + 1;
        return new Move(row, column, destinationRow, currentColumn);
      }

    } else {
      if (row == 3 && isPawnAdjacentToLastMovedPawn(row, column)) {
        destinationRow = row - 1;
        return new Move(row, column, destinationRow, currentColumn);
      }
    }

    return null;

  }

  public boolean isEnPassantCapture(Move move) {
    if (move == null) {
      throw new IllegalArgumentException("The move is empty");
    }
    Piece destinationPiece = getPieceAt(move.getEndRow(), move.getEndColumn());
    if (destinationPiece != null) {
      return false;
    }
    Piece pawn = getPieceAt(move.getStartRow(), move.getStartColumn());
    Piece enemyPawn = getPieceAt(move.getStartRow(), move.getEndColumn());

    if (!(enemyPawn instanceof Pawn)) {
      return false;
    }
    if (!(pawn instanceof Pawn)) {
      return false;
    }
    Move enPassantMove = getEnpassantMove(move.getStartRow(), move.getStartColumn());
    if (enPassantMove != null) {
      if (enPassantMove.getStartRow() == move.getStartRow() &&
          enPassantMove.getStartColumn() == move.getStartColumn() &&
          enPassantMove.getEndRow() == move.getEndRow() &&
          enPassantMove.getEndColumn() == move.getEndColumn()) {
        return true;
      }
    }
    return false;
  }
}
