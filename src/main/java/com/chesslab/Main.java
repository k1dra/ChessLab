package com.chesslab;

import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
public class Main {
   public static void main(String[] args) {
      PlayerManager playerManager = new PlayerManager();
      Path PlayerFilePath = Path.of("players.txt");
      PlayerFileHandler playerFileHandler =new PlayerFileHandler();
      try{
   playerFileHandler.loadPlayers(PlayerFilePath,playerManager);
      }
      catch(IOException e){
         System.out.println("Players loading error : "+e.getMessage());
         return;
      }
      Path filePath = Path.of("games.txt");
      GameManager gameManager = new GameManager(playerManager);
      GameFileHandler fileHandler = new GameFileHandler();
     
      try{
          fileHandler.loadGames(filePath,gameManager,playerManager);
          System.out.println("Loading Games successfull");

      }
      catch(IOException e){
          System.out.println("Game Loading error : " + e.getMessage());
          return;
      }
    
      ArrayList <ChessGame> games = gameManager.getAllGames();
        int index =0;
         for(ChessGame game : games){
          
            System.out.println("=====Game "+(index+1)+"============");
            game.displayGameInfo();
            index++;
         }
   
   Player magnus = playerManager.findPlayerByUsername("magnus");
    Player hikaru = playerManager.findPlayerByUsername("hikaru");
  ChessGame game= gameManager.createGame(magnus,hikaru);
  System.out.println(game.getGameId()) ;
      
      

   }

}
