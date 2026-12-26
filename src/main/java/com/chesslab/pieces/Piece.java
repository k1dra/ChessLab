package com.chesslab.pieces;
import java.util.List;
import com.chesslab.*;

public abstract class Piece {
    private final PieceColor  color;
    public Piece(PieceColor color){
        if(color == null){
            throw new IllegalArgumentException("Invalid color");
        }
        this.color = color;
    }
    public PieceColor getColor(){
        return color;
    }
    public abstract List<Move> getPossibleMoves(ChessBoard board ,int row,int column);
 
    public abstract List<Move> getAttackMoves(ChessBoard board,int row ,int column);

}
