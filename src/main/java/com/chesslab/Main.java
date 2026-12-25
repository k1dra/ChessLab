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
    
       int[] rows = {0, 0, 0, 0, 0, 1};
       int[] columns = {0, 1, 2, 3, 4, 4};
   
      Piece[] pieces ={
        new Rook(PieceColor.WHITE),
        new Knight(PieceColor.WHITE),
        new Bishop(PieceColor.WHITE),
        new Queen(PieceColor.WHITE),
        new King(PieceColor.WHITE),
        new Pawn(PieceColor.WHITE),
    

      };
      board.placePiece(pieces[0], 0, 0);
      board.placePiece(pieces[1],0,1);
      board.placePiece(pieces[2],0,2);
      board.placePiece(pieces[3],0,3);
      board.placePiece(pieces[4],0,4);
      board.placePiece(pieces[5],1,4);

    for(int i=0;i<6;i++){
        int count = 0;
      List<Move> moves =pieces[i].getPossibleMoves(board,rows[i],columns[i]);
         for(Move move: moves){
          
          count++;
         }
     System.out.println("The number of Possible moves for class : "+pieces[i].getClass().getSimpleName()+" is "+ count);

    }
}
}