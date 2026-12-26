package com.chesslab.pieces;

import com.chesslab.ChessBoard;
import com.chesslab.Move;
import java.util.List;
import java.util.ArrayList;

public class Queen  extends Piece{
      public Queen(PieceColor color) {
        super(color);
    }
    @Override
  public  List<Move> getPossibleMoves(ChessBoard board ,int row,int column){
    ArrayList<Move> moves = new ArrayList<>();
    Piece rook = new Rook(getColor());
  
    Piece bishop = new Bishop(getColor());
    moves.addAll(rook.getPossibleMoves(board, row, column));
    moves.addAll(bishop.getPossibleMoves(board,row,column));
    
   


  return  moves;
  }
    @Override
  public  List<Move> getAttackMoves(ChessBoard board,int row ,int column){
    ArrayList<Move> moves = new ArrayList<>();
     Piece rook = new Rook(getColor());
  
    Piece bishop = new Bishop(getColor());
    moves.addAll(rook.getAttackMoves(board, row, column));
    moves.addAll(bishop.getAttackMoves(board,row,column));
    
    return moves;
  }
}
