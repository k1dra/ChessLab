package com.chesslab;
import com.chesslab.pieces.Piece;
import com.chesslab.pieces.PieceColor;
import com.chesslab.pieces.Rook;
import com.chesslab.ChessBoard;
import com.chesslab.pieces.Bishop;
import com.chesslab.Move;
import java.util.ArrayList;
import java.util.List;
public class Main {
   public static void main(String[] args) {
     ChessBoard board = new ChessBoard();
      Piece rook = new Rook(PieceColor.WHITE);
      Piece bishop = new Bishop(PieceColor.WHITE);
      board.placePiece(bishop,3,3);
      board.placePiece(rook,5,5);
      List<Move> moves = bishop.getPossibleMoves(board,3,3);
      int count =0;

       for(Move move : moves){
         count++;
       }
       System.out.println("The number of possible moves for the bishop is : "+count);
   }
}