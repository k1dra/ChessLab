package com.chesslab;
import com.chesslab.pieces.Piece;
import com.chesslab.pieces.PieceColor;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.Pawn;
import com.chesslab.pieces.Knight;
import com.chesslab.ChessBoard;
import com.chesslab.pieces.Bishop;
import com.chesslab.pieces.King;
import com.chesslab.pieces.Rook;
import com.chesslab.pieces.Queen;
//import com.chesslab.Move;
//import java.util.ArrayList;
import java.util.List;

public class Main {
   public static void main(String[] args) {
ChessBoard board = new ChessBoard();

board.placePiece(new King(PieceColor.WHITE), 4, 0);
board.placePiece(new Rook(PieceColor.BLACK), 4, 7);
board.placePiece(new King(PieceColor.BLACK), 7, 4);

board.placePiece(new Pawn(PieceColor.WHITE), 4, 2);
board.placePiece(new Pawn(PieceColor.BLACK), 6, 3);

// Black plays d7-d5
board.movePiece(new Move(6, 3, 4, 3));

// White attempts en passant: c5-d6
Move enPassant = board.getEnpassantMove(4, 2);

System.out.println(enPassant != null);
System.out.println(board.isMoveLegal(enPassant));
System.out.println(board.getPieceAt(4, 0) instanceof King);
System.out.println(board.getPieceAt(4, 2) instanceof Pawn);
System.out.println(board.getPieceAt(4, 3) instanceof Pawn);
System.out.println(board.getPieceAt(4, 7) instanceof Rook);
System.out.println(board.getEnpassantMove(4, 2) != null);
    }
}
