package com.chesslab;
import com.chesslab.pieces.Piece;
import com.chesslab.pieces.PieceColor;
import com.chesslab.pieces.Pawn;
import com.chesslab.pieces.Knight;
import com.chesslab.ChessBoard;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.King;
import com.chesslab.pieces.Rook;
import com.chesslab.pieces.Queen;
import com.chesslab.Move;
import java.util.ArrayList;
import java.util.List;

public class Main {
   public static void main(String[] args) {
     ChessBoard board = new ChessBoard();
      Piece rook = new Rook(PieceColor.BLACK);
      Piece knight  = new Knight(PieceColor.WHITE);
    Piece queen = new Queen(PieceColor.BLACK);
     
      board.placePiece(queen,3,3);
    
      int count = 0;
      List<Move> moves = board.getPossibleMoves(3,3);
         for(Move move: moves){
          
          count++;
         }
     System.out.println("Possible moves : "+count);

    }
}
