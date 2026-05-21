package minesweeper1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.SortedSet;

public class MatchDataset {

    private SortedSet<MatchSummary> matches;

    public MatchDataset() {
        this.matches = new TreeSet<>();
    }

    public void addMatch(MatchSummary match) {
        matches.add(match);
    }

    public SortedSet<MatchSummary> getMatches() {
        return matches;
    }

    public static MatchDataset parseFromFile(String filename) throws IOException {
        MatchDataset dataset = new MatchDataset();

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;
        boolean firstLine = true;  

        while ((line = reader.readLine()) != null) {
            if (firstLine) {
                firstLine = false;  
                continue;
            }
            if (!line.trim().isEmpty()) {
                MatchSummary match = Factory.parseMatch(line);
                dataset.addMatch(match);
            }
        }
        reader.close();

        return dataset;
    }

    public Double getAverageClicksByResult(String result) {

        return matches.stream()
            .filter(m -> m.getResult().equals(result))  
            .mapToInt(MatchSummary::getTotalClicks)       
            .average()                                  
            .orElse(0.0);                        
    }

    public MatchSummary getMatchWithHighestClickRate() {
        return matches.stream()
            .max(Comparator.comparing(m -> {
              
                long time = m.getTimeMs() == 0 ? 1 : m.getTimeMs();
                return (double) m.getTotalClicks() / time;
            }))
            .orElse(null); 
    }


    public Double getWinRate() {
        if (matches.isEmpty()) {
            return 0.0;
        }

        long victories = matches.stream()
            .filter(m -> m.getResult().equals("VICTORY"))
            .count();

        return (victories * 100.0) / matches.size();
    }

    public long getNumberOfMatchesByResult(String result) {
        return matches.stream()
            .filter(m -> m.getResult().equals(result))
            .count();
    }

    public MatchSummary getFastestVictory() {
        return matches.stream()
            .filter(m -> m.getResult().equals("VICTORY"))
            .findFirst()
            .orElse(null);
    }
}
