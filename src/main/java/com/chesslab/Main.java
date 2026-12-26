package com.chesslab;
import com.chesslab.pieces.Piece;
import com.chesslab.pieces.PieceColor;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.Pawn;
import com.chesslab.pieces.Knight;
import com.chesslab.ChessBoard;
import com.chesslab.pieces.Bishop;
//import com.chesslab.pieces.King;
import com.chesslab.pieces.Rook;
import com.chesslab.pieces.Queen;
//import com.chesslab.Move;
//import java.util.ArrayList;
import java.util.List;

public class Main {
   public static void main(String[] args) {
     ChessBoard board = new ChessBoard();
      Piece rook = new Rook(PieceColor.WHITE);
      Piece knight  = new Knight(PieceColor.WHITE);
      Piece queen = new Queen(PieceColor.WHITE);
     Piece bishop = new Bishop(PieceColor.WHITE);
     Piece pawn  = new Pawn (PieceColor.BLACK);

      board.placePiece(rook,3,3);
     
      System.out.println(board.isSquareAttacked(5, 3, PieceColor.BLACK));
 

     
    }
}
