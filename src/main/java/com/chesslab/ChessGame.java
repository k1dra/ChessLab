package com.chesslab;
public class ChessGame {
    private Player whitePlayer;
    private Player blackPlayer;
    private GameResult result;
    private int gameId;
    private static int nextGameId=1;

    public ChessGame(Player white,Player black){
         this(white,black,nextGameId++);
      
    }
    public ChessGame(int gameId,Player white,Player black){
           this(white,black,gameId);
      
     
        nextGameId=Math.max(nextGameId,gameId+1);

    }
    private ChessGame(Player white ,Player black,int gameId){
    
         if(white==null){
            throw new IllegalArgumentException("Player can't be null");
        }
      
        if(black==null){
            throw new IllegalArgumentException("player can't be null");
        }
        if(gameId<1){
            throw new IllegalArgumentException("Invalid Game Id");
        }

        this.whitePlayer= white;
        this.blackPlayer = black;
        this.result  = GameResult.ONGOING;
        this.gameId=gameId;
    }
    public void displayGameInfo(){
        System.out.println("white Player : "+whitePlayer.getUsername());
        System.out.println("Black Player : "+blackPlayer.getUsername());
         System.out.println("Result : "+result);
    }
    public void setResult(GameResult result){
        if(result==null){
            throw new IllegalArgumentException("The result can't be empty or null");
        }
       this.result= result;
    }
    public GameResult getResult(){
          return result;
    }

    public Player getWhitePlayer(){
        return whitePlayer;
    }
     public Player getBlackPlayer(){
        return blackPlayer;
     }
     public int getGameId(){
         return gameId;
     }
}
