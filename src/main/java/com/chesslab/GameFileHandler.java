package com.chesslab;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
public class GameFileHandler {
    public void saveGames(Path filePath,GameManager gameManager)throws IOException{
    ArrayList<ChessGame> games = gameManager.getAllGames();
    List<String> records = new ArrayList<>();

    for(ChessGame game : games){
        records.add(game.getGameId()+","+
        game.getWhitePlayer().getUsername()
        +","+game.getBlackPlayer().getUsername()
        +","+game.getResult());
    }
    Files.write(filePath,records);
    }
    public void loadGames(Path filePath,GameManager gameManager,PlayerManager playerManager) throws IOException{
         List<String> records = Files.readAllLines(filePath);
        
          
          for(String record : records){
              if(record.isBlank()){
                continue;
             }
             String [] data=record.split(",");
           
             if(data.length!=4){
               System.out.println("Invalid record");
               continue;
             }


            
             try{
                 int gameId=Integer.parseInt(data[0]);
                 Player player1 =playerManager.findPlayerByUsername(data[1]);
            
                Player player2 =playerManager.findPlayerByUsername(data[2]);
              if(player1==null||player2==null){
                System.out.println("Player not found");
                continue;
            }
             GameResult result =GameResult.valueOf(data[3]);


            
            ChessGame game = new ChessGame(gameId,player1,player2);
            game.setResult(result);
            gameManager.addGame(game);
             }
             catch(IllegalArgumentException e){
              System.out.println("Invalid  Game record : "+e.getMessage());
             }
            
            
          }
        }
        
        
    }
    

