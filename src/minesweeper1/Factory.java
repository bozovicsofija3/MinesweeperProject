package minesweeper1;

public class Factory {

    public static MatchSummary parseMatch(String csvLine) {
     
        String[] parts = csvLine.split(",");

        int matchId = Integer.parseInt(parts[0].trim());
        String botType = parts[1].trim();
        String result = parts[2].trim();
        long timeMs = Long.parseLong(parts[3].trim());
        int totalClicks = Integer.parseInt(parts[4].trim());

        return new MatchSummary(matchId, botType, result, timeMs, totalClicks);
    }
}