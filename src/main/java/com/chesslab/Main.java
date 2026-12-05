package com.chesslab;
public class Main{
   public static void main(String[] args){
     PlayerManager playerManager = new PlayerManager();
     Player p1=new Player("Magnus","magnus",2850);
     Player p2=new Player("Hikaru","hikaru",2800);

  playerManager.addPlayer(p1);
  playerManager.addPlayer(p2);
  
    GameManager manager=new GameManager(playerManager);
    ChessGame game = manager.createGame(p1, p2);
    game.displayGameInfo();
Player stranger = new Player("Unknown", "unknown", 1200);


try{
ChessGame invalidGame = manager.createGame(stranger, p1);
}
catch(IllegalArgumentException e){ 
System.out.println(e.getMessage());
}
manager.displayAllGames();




   }
  
}
