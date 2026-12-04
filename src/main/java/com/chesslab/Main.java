package com.chesslab;
import java.util.ArrayList;
public class Main {
  public static void main(String args[]){

       Player p1=new Player ("magnus carlson","magnus",2850);
       Player p2=new Player ("Hikaru Nakamura","Hikaru",2800);
       Player p3=new Player ("Bobby fischer","bobby",2875);

       ChessGame game1 = new ChessGame(p1,p2);
       ChessGame game2 = new ChessGame(p1,p3);
       ChessGame game3 = new ChessGame(p2,p3);
      
  GameManager manager  = new GameManager ();
//adding gGame
  manager.addGame(game1);
  manager.addGame(game2);
  manager.addGame(game3);

  //printing game Id

  System.out.println(game1.getGameId());
  System.out.println(game2.getGameId());
  System.out.println(game3.getGameId());

ChessGame foundGame = manager.findGameById(2);
//searching for a agame
if (foundGame != null) {
    foundGame.displayGameInfo();
} else {
    System.out.println("Game not found!");
}
//deleting a game
manager.removeGameId(1);
manager.displayAllGames();

System.out.println(manager.removeGameId(8));




     
    
  }
}
