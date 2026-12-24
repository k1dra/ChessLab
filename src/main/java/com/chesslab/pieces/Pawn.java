package com.chesslab.pieces;

import java.util.ArrayList;
import java.util.List;

import com.chesslab.ChessBoard;
import com.chesslab.Move;

public class Pawn extends Piece {
    public Pawn(PieceColor color){
        super(color);
    }
    @Override
  public  List<Move> getPossibleMoves(ChessBoard board ,int row,int column){
    ArrayList<Move> moves = new ArrayList<>();
  return  moves;
  }
}
