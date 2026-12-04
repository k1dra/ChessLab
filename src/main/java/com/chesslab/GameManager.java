package com.chesslab;
  import java.util.ArrayList;
public class GameManager {
    private ArrayList <ChessGame> games;
    public GameManager(){
      this.games = new ArrayList<>();
    }
    public void addGame(ChessGame game){
        if(game==null){
            throw new IllegalArgumentException("Invalid Game");
        }
        
     games.add(game);
}
  public void displayAllGames(){
    if(games.isEmpty()){
        System.out.println("There is no games recorded!!!");
    }else{
     int index=0;
       for(ChessGame game:games){
          System.out.print("Games "+(index+1)+" :");
          game.displayGameInfo();
          index++;
       }
  }
    }
    
}

