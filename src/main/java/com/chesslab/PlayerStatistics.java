package com.chesslab;

public class PlayerStatistics {
    private int wins;
    private int losses;
    private int draws;
    
    public int getTotalWins(){
        return wins;
    }
    public int getTotalLosses(){
     return losses;
    }
    public int getTotalDraws(){
        return draws;
    }
    public int getTotalGames(){
        return wins+losses+draws;
    }
    public void recordWin(){
       wins++;
    }
    public void recordLoss(){
        losses++;
    }
    public void recordDraw(){
        draws++;
    }
    public double getWinRate(){
        if(getTotalGames()==0){
            return 0.0;
        }
        return ((double)wins/getTotalGames())*100;
    }
  
    
    }

