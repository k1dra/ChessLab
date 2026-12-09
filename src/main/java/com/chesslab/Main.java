package com.chesslab;

import java.nio.file.Path;
import java.util.List;
import java.io.IOException;

public class Main {
   public static void main(String[] args) {
      PlayerManager playerManager = new PlayerManager();
     
      Path filePath = Path.of("players.txt");
      PlayerFileHandler fileHandler = new PlayerFileHandler();
      try{
         fileHandler.loadPlayers(filePath,playerManager);

      }
      catch(IOException e){
         System.out.println("Player loading error  : "+e.getMessage());
      }

    Player loaded1 = playerManager.findPlayerByUsername("magnus");
    Player loaded2  = playerManager.findPlayerByUsername("hikaru");
    if(loaded1==null){
         System.out.println("Cann't find the Player ");

    }
    else{
        loaded1.displayInfo();
    }
    if(loaded2 == null){
     System.out.println("Cann't find the Player");
    }
    else{
      loaded2.displayInfo();
    }
  
   



   }

}
