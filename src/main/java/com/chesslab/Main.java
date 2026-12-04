package com.chesslab;
import java.util.ArrayList;
public class Main {
  public static void main(String args[]){
       Player p1=new Player ("magnus carlson","magnus",2850);
       Player p2=new Player ("Hikaru Nakamura","Hikaru",2800);
       Player p3=new Player ("Bobby fischer","bobby",2875);
       ChessGame game1 = new ChessGame(p1,p2);
       ChessGame game2 = new ChessGame(p1,p3);
       
      
    GameManager manager  = new GameManager ();
        manager.addGame(game1);
        manager.addGame(game2);
      manager.displayAllGames();
      


     
    
  }
}
