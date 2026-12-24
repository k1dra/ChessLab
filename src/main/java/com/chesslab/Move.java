package com.chesslab;

public class Move {
 private final int startRow ;
 private final int endRow;
 private final int startColumn;
 private final int endColumn;


   public Move (int startRow,int startColumn,int endRow,int endColumn){
    if((startRow < 0 || startRow>7)||(endRow < 0 || endRow>7)||(startColumn < 0 || startColumn>7)||(endColumn<0||endColumn > 7) ){
         throw new IllegalArgumentException("Invalid coordinates");
    }
    this.startRow=startRow;
    this.startColumn = startColumn;
    this.endRow = endRow;
    this.endColumn = endColumn;
   }
   public int getStartRow(){
    return startRow;
   }
    public int getStartColumn(){
    return startColumn;
   }
    public int getEndRow(){
    return endRow;
   }
    public int getEndColumn(){
    return endColumn;
   }

}
