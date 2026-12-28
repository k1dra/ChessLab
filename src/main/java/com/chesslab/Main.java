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

King whiteKing = new King(PieceColor.WHITE);
Rook whiteRook = new Rook(PieceColor.WHITE);
Rook blackRook = new Rook(PieceColor.BLACK);

board.placePiece(whiteKing, 0, 4);
board.placePiece(whiteRook, 0, 7);
board.placePiece(blackRook, 1, 7);

MoveUndoInfo undo = board.makeTemporaryMove(new Move(1, 7, 0, 7));

System.out.println(board.getPieceAt(0, 7) == blackRook); // true
System.out.println(board.canCastleKingSide(PieceColor.WHITE)); // false

board.undoTemporaryMove(undo);

System.out.println(board.getPieceAt(0, 7) == whiteRook); // true
System.out.println(board.getPieceAt(1, 7) == blackRook); // true
System.out.println(board.canCastleKingSide(PieceColor.WHITE)); // true
    }
}
