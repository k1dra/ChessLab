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
    
}
