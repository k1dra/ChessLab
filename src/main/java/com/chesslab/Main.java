package com.chesslab;

import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
public class Main {
   public static void main(String[] args) {
      PlayerManager playerManager = new PlayerManager();
      Player magnus = new Player("Magnus", "magnus",2850);
      Player hikaru = new Player("Hikaru","hikaru",2800);
      Player me = new Player("Kidus","kidra",1505);

      playerManager.addPlayer(magnus);
      playerManager.addPlayer(hikaru);
      playerManager.addPlayer(me);
      GameManager gameManager = new GameManager(playerManager);
      
     
     
       ChessGame game = gameManager.createGame(magnus,hikaru);
      game.setResult(GameResult.ONGOING);
    
      PlayerStatistics stats =gameManager.getPlayerStatistics(magnus);
     
      PlayerStatistics statsNoGames =gameManager.getPlayerStatistics(me);
      PlayerStatistics ongoing  =gameManager.getPlayerStatistics(me);
       System.out.println("NO games  : "+statsNoGames.getTotalWins()+","+statsNoGames.getTotalLosses()+","+statsNoGames.getTotalDraws());
       System.out.println("ONly ongoing : "+ongoing.getTotalWins()+","+ongoing.getTotalLosses()+","+ongoing.getTotalDraws());
    
       System.out.println("\n");
   }

}
