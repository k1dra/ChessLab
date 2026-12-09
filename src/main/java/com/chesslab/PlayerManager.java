package com.chesslab;

import java.util.ArrayList;

public class PlayerManager {
    private ArrayList<Player> players;

    public PlayerManager() {
        this.players = new ArrayList<>();

    }

    public boolean addPlayer(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("The Player can't be NULL");
        }

        for (Player p : players) {
            if (player.getUsername().equalsIgnoreCase(p.getUsername())) {
                return false;
            }
        }

        players.add(player);
        return true;

    }
    public Player findPlayerByUsername(String username){
        if(username==null||username.isBlank() ){
            throw new IllegalArgumentException("The username can't be NUll");
        }
        for(Player p:players){
            if(p.getUsername().equalsIgnoreCase(username)){
                   
                   return p;
            }
          
        }
        return null;
      }
      public boolean isRegistered(Player player){
         if(player==null){
            return false;
         }
         for(Player p:players){
            if(player==p){
                return true;

            }
         }
        return false;
      }
      public ArrayList<Player> getAllPlayers(){
        return new ArrayList <> (players);
      }
}
