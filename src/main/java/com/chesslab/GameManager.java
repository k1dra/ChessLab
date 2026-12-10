package com.chesslab;

import java.util.ArrayList;

public class GameManager {
    private ArrayList<ChessGame> games;
    private PlayerManager playerManager;
    public GameManager(PlayerManager playerManager) {
        this.games = new ArrayList<>();
        if(playerManager==null){
            throw new IllegalArgumentException("Invalid Player Manager");
        }
        this.playerManager=playerManager;
    }

    public void addGame(ChessGame game) {
        if (game == null) {
            throw new IllegalArgumentException("Invalid Game");
        }
        if(!(playerManager.isRegistered(game.getWhitePlayer()))
            ||!(playerManager.isRegistered(game.getBlackPlayer()))){
          
                throw new IllegalArgumentException("Invalid Player");
                }

        games.add(game);
    }

    public void displayAllGames() {
        if (games.isEmpty()) {
            System.out.println("There is no games recorded!!!");
        } else {
            int index = 0;
            for (ChessGame game : games) {
                System.out.println("Games " + (index + 1)+"\n========================= ");
                game.displayGameInfo();
                index++;
            }
        }
    }

    public ChessGame findGameById(int id) {

        for (ChessGame game : games) {
            if (game.getGameId() == id) {
                return game;

            }
        }
        return null;

    }

    public boolean removeGameById(int id){
       
         ChessGame game = findGameById(id);
        if(game!=null){
        
            return   games.remove(game);
        }
        else{
          return   false;
        }
      
      
    }

 public ArrayList <ChessGame> findGamesByPlayer(Player p){
    if(p==null){
        throw new IllegalArgumentException("The player can't be NUll");
    }

    ArrayList<ChessGame> games=new ArrayList<>();
     for(ChessGame game:this.games){
        if(p==game.getWhitePlayer()||p==game.getBlackPlayer()){
        games.add(game);
        }
     }
     return games;
 }
 public ChessGame createGame(Player white,Player black){
    ChessGame game =new ChessGame(white,black);
      addGame(game);
     return game;
   
 }
 public ArrayList<ChessGame> getAllGames(){
    return new ArrayList<>(games);
 }

 public PlayerStatistics getPlayerStatistics(Player player){
     if(player==null){
            throw new IllegalArgumentException();
        }
    PlayerStatistics stats = new PlayerStatistics();
    
   for(ChessGame game : games){
       
      if(player!=game.getWhitePlayer()&&player!=game.getBlackPlayer()){
         continue;
      }
      if(game.getResult()==GameResult.ONGOING){
        continue;
      }

    if(game.getResult()==GameResult.DRAW){
        stats.recordDraw();
    }

      else if((player==game.getWhitePlayer()&&
      game.getResult()==GameResult.WHITE_WON)
      ||(player==game.getBlackPlayer()&&game.getResult()==GameResult.BLACK_WON)
    )
    {
        stats.recordWin();
      }
     else{
        stats.recordLoss();
     }

   }

  return stats;
}
}
