package minesweeper1;

import java.io.FileWriter;
import java.io.IOException;

public class GamesSimulator {

    public static Player createBot(Board board) {
        return new Player(board);
    }

    public static void main(String[] args) throws IOException {
        int numberOfGames = 1000;  
        int boardSize = 8;          
        int numberOfMines = 3;     
        
        FileWriter writer = new FileWriter("matches.csv");

        writer.write("MatchId,BotType,Result,TimeMs,TotalClicks\n");

        for (int matchId = 1; matchId <= numberOfGames; matchId++) {

            Board board = new Board(boardSize, numberOfMines);
            Player bot = createBot(board);

            long startTime = System.nanoTime();

            GameOutcome outcome;
            do {
                outcome = bot.playTurn();
            } while (outcome == GameOutcome.IN_PROGRESS);

            long endTime = System.nanoTime();
            long timeMs = (endTime - startTime) / 1_000;

            int totalClicks = bot.getMoveHistory().size();
            
            String result = (outcome == GameOutcome.VICTORY) ? "VICTORY" : "DEFEAT";

            writer.write(matchId + ",RandomBot," + result + "," + timeMs + "," + totalClicks + "\n");
        }

        writer.close();
        System.out.println("Simulacija završena! Rezultati su u fajlu matches.csv");
    }
}
