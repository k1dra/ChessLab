package com.chesslab;

import java.nio.file.Path;
import java.io.IOException;

public class Main {
   public static void main(String[] args) {
      PlayerManager playerManager = new PlayerManager();
      GameManager gameManager = new GameManager(playerManager);
      Player p1=new Player("Magnus","magnus",2850);
      Player p2=new Player("Hikaru","hikaru",2800);
      playerManager.addPlayer(p1);
      playerManager.addPlayer(p2);
     ChessGame game1 = gameManager.createGame(p1,p2);
     ChessGame game2 =gameManager.createGame(p2,p1);
     game1.setResult(GameResult.WHITE_WON) ;
     game2.setResult(GameResult.BLACK_WON);
    
      Path filePath = Path.of("games.txt");
      GameFileHandler fileHandler = new GameFileHandler();
   
    
         try{
         fileHandler.saveGames(filePath,gameManager);
         System.out.println("-------File save successfully-------");
 
      }
        catch(IOException e){
         System.out.println("Game Saving  error  : "+e.getMessage());
      }


      
      

   }

}
