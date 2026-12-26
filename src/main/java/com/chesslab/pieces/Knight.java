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
    int nextRow;
    int nextColumn;
     int []rowOffsets    = {2,2,-2,-2,1,1,-1,-1};
     int []columnOffsets = {1,-1,1,-1,2,-2,2,-2};
     for(int i=0;i<8;i++){
      nextRow=row + rowOffsets[i];
      nextColumn = column + columnOffsets[i];

        if(nextRow>=0&&nextRow<8
          && nextColumn>=0 && nextColumn < 8){
            Piece nextPiece = board.getPieceAt(nextRow,nextColumn);
            if(nextPiece ==null){
               moves.add(new Move(row,column,nextRow,nextColumn));
            }
            else{
              if(nextPiece.getColor()!=getColor()){
              moves.add(new Move(row,column,nextRow,nextColumn));
              }
           
            }
          }
       }
      
  return  moves;
 
  }
   @Override
  public List<Move> getAttackMoves(ChessBoard board,int row,int column){
    ArrayList<Move> moves = new ArrayList<>();
     int nextRow;
    int nextColumn;
     int []rowOffsets    = {2,2,-2,-2,1,1,-1,-1};
     int []columnOffsets = {1,-1,1,-1,2,-2,2,-2};
     for(int i=0;i<8;i++){
      nextRow=row + rowOffsets[i];
      nextColumn = column + columnOffsets[i];

       if(nextRow>=0&&nextRow<8
         && nextColumn>=0 && nextColumn < 8){

          
               moves.add(new Move(row,column,nextRow,nextColumn));
            
        
          }
    
  }
  return moves;
}
}
