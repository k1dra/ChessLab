package com.chesslab;

import java.nio.file.Path;
import java.nio.file.Files;
import java.util.List;
import java.io.IOException;
import java.util.ArrayList;

public class PlayerFileHandler {

    public void loadPlayers(Path filePath, PlayerManager playerManager) throws IOException {

        List<String> records = Files.readAllLines(filePath);
        for (String record : records) {
            if (record.isBlank()) {
                continue;
            }
            String[] data = record.split(",");
            if (data.length != 3) {
                System.out.print("Invalid Information");
                continue;
            }
           
            try {
                String name = data[0];
                String username = data[1];
                int rating = Integer.parseInt(data[2]);
              
                Player player = new Player(name, username, rating);
               
              
                
             if(!playerManager.addPlayer(player)){
                  System.out.println("Duplicate player skipped: " + username);
             } 

         
            
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid player record : " + e.getMessage());
            }
           
    
        }
    }

    public void savePlayers(Path filePath,PlayerManager playerManager)throws IOException{
       ArrayList<Player> players = playerManager.getAllPlayers();
        List<String> records=new ArrayList<>();

         for(Player player : players){
             records.add(player.getName()+","+player.getUsername()+","+player.getRating());

         }
         Files.write(filePath,records);
    }

}
