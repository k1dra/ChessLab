package com.chesslab;
import com.chesslab.pieces.Piece;
import com.chesslab.pieces.PieceColor;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.Pawn;
import com.chesslab.pieces.Knight;
import com.chesslab.ChessBoard;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.King;
import com.chesslab.pieces.Rook;
import com.chesslab.pieces.Queen;
//import com.chesslab.Move;
//import java.util.ArrayList;
import java.util.List;

public class Main {
   public static void main(String[] args) {
     ChessBoard board = new ChessBoard();
      Piece rook = new Rook(PieceColor.WHITE);
      Piece knight  = new Knight(PieceColor.BLACK);
      Piece queen = new Queen(PieceColor.WHITE);
     Piece bishop = new Bishop(PieceColor.WHITE);
     Piece pawn  = new Pawn (PieceColor.BLACK);
     Piece king = new King(PieceColor.WHITE);
  
      board.placePiece(rook,3,0);
      board.placePiece(knight,3,5);
      board.makeTemporaryMove(new Move(3,0,3,5));
      

      System.out.println("temporary Move at from 3,3 -> 3,5"+"Piece at 3,5 "+board.getPieceAt(3,5).getClass().getSimpleName());
     board.undoTemporaryMove(new MoveUndoInfo(rook,knight,3,0,3,5));

         System.out.println("temporary Move at from 3,3 -> 3,5"+"Piece at 3,0"+board.getPieceAt(3,0).getClass().getSimpleName()+"Piece at 3,5  "+board.getPieceAt(3,5).getClass().getSimpleName());
     
    }
}
