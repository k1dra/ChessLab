package com.chesslab.pieces;

import com.chesslab.ChessBoard;
import com.chesslab.Move;
import java.util.List;
import java.util.ArrayList;
public class Knight  extends Piece{
      public Knight(PieceColor color) {
        super(color);
    }
    @Override
  public  List<Move> getPossibleMoves(ChessBoard board ,int row,int column){
    ArrayList<Move> moves = new ArrayList<>();
  return  moves;
  }
}
