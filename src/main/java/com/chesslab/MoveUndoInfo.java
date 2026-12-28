package com.chesslab;
 import com.chesslab.pieces.Piece;
public class MoveUndoInfo {
    private  final Piece movingPiece;
    private final Piece capturedPiece;
    private  final int startRow;
    private  final int startColumn;
    private  final int endRow;
    private  final int endColumn;
    private final boolean whiteKingSide ;
    private final boolean whiteQueenSide;
    private final boolean blackKingSide ;
    private final boolean blackQueenSide;

   public  MoveUndoInfo(Piece movingPiece,Piece capturedPiece,int startRow,int startColumn,int endRow,int endColumn,
    boolean whiteKingSide,boolean whiteQueenSide,boolean blackKingSide,boolean blackQueenSide){
        if(movingPiece==null 
            || startRow < 0||startRow > 7 ||
            startColumn < 0||startColumn > 7 || 
            endRow < 0 || endRow>7||
            endColumn < 0 || endColumn > 7){
                throw new IllegalArgumentException("Invalid input");
            }
            this.movingPiece = movingPiece;
            this.capturedPiece = capturedPiece;
            this.startRow = startRow;
            this.startColumn = startColumn;
            this.endRow = endRow;
            this.endColumn = endColumn;
            this.whiteKingSide = whiteKingSide;
            this.whiteQueenSide = whiteQueenSide;
            this.blackKingSide = blackKingSide;
            this.blackQueenSide = blackQueenSide;
    }
    public Piece  getMovingPiece(){
        return movingPiece;
    }
    public Piece getCapturedPiece(){
        return capturedPiece;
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
    public boolean getWhiteKingSide(){
    return whiteKingSide;
    }

    public boolean getWhiteQueenSide(){
    return whiteQueenSide;
    }

    public boolean getBlackKingSide(){
    return blackKingSide;
    }

    public boolean getBlackQueenSide(){
    return blackQueenSide;
    }
    
}
 