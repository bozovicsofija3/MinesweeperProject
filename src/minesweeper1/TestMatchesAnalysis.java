package minesweeper1;

public class TestMatchesAnalysis {

    public static void main(String[] args) throws Exception {

        System.out.println("========================================");
        System.out.println("   ANALIZA MINESWEEPER SIMULACIJE");
        System.out.println("========================================\n");

        MatchDataset dataset = MatchDataset.parseFromFile("matches.csv");

        System.out.println("Ukupno učitano partija: " + dataset.getMatches().size());
        System.out.println("Broj pobjeda: " + dataset.getNumberOfMatchesByResult("VICTORY"));
        System.out.println("Broj poraza: " + dataset.getNumberOfMatchesByResult("DEFEAT"));
        System.out.printf("Procenat pobjeda: %.2f%%%n", dataset.getWinRate());
        System.out.println();

        double avgClicksVictory = dataset.getAverageClicksByResult("VICTORY");
        System.out.println("1. Prosječan broj klikova u POBJEDNIČKIM partijama:");
        System.out.printf("   %.2f klikova%n%n", avgClicksVictory);

        double avgClicksDefeat = dataset.getAverageClicksByResult("DEFEAT");
        System.out.println("2. Prosječan broj klikova u IZGUBLJENIM partijama:");
        System.out.printf("   %.2f klikova%n%n", avgClicksDefeat);

        MatchSummary fastestClicker = dataset.getMatchWithHighestClickRate();
        System.out.println("3. Partija s najvećom stopom klikova (klikovi/ms):");
        if (fastestClicker != null) {
            long time = fastestClicker.getTimeMs() == 0 ? 1 : fastestClicker.getTimeMs();
            double rate = (double) fastestClicker.getTotalClicks() / time;
            System.out.println("   " + fastestClicker);
            System.out.printf("   Stopa klikova: %.4f klikova/ms%n%n", rate);
        }

        System.out.println("4. Najbrža odigrana partija (po vremenu):");
        MatchSummary fastest = dataset.getMatches().first();
        System.out.println("   " + fastest);
        System.out.println();

        System.out.println("5. Najbrža pobjednička partija:");
        MatchSummary fastestVictory = dataset.getFastestVictory();
        if (fastestVictory != null) {
            System.out.println("   " + fastestVictory);
        } else {
            System.out.println("   Nema pobjedničkih partija u dataset-u.");
        }

        System.out.println("\n========================================");
        System.out.println("   ANALIZA ZAVRŠENA");
        System.out.println("========================================");
    }
}

