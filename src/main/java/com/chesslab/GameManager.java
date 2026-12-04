package com.chesslab;

import java.util.ArrayList;

public class GameManager {
    private ArrayList<ChessGame> games;

    public GameManager() {
        this.games = new ArrayList<>();
    }

    public void addGame(ChessGame game) {
        if (game == null) {
            throw new IllegalArgumentException("Invalid Game");
        }

        games.add(game);
    }

    public void displayAllGames() {
        if (games.isEmpty()) {
            System.out.println("There is no games recorded!!!");
        } else {
            int index = 0;
            for (ChessGame game : games) {
                System.out.print("Games " + (index + 1) + " :");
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

    public boolean removeGameId(int id){
       
         ChessGame game = findGameById(id);
        if(game!=null){
        
         return   games.remove(game);
        }
        else{
          return   false;
        }
      
      
    }

}
