package minesweeper1;

import java.util.Random;

public class Board {

	private Cell[][] grid;

    private int size;

    
    private int numMines;

    
    public Board(int size, int numMines) {
        
        if (size <= 0) {
            throw new IllegalArgumentException("Veličina table mora biti pozitivna!");
        }
        if (numMines < 0 || numMines >= size * size) {
            throw new IllegalArgumentException("Broj mina mora biti između 0 i " + (size * size - 1));
        }

        this.size = size;
        this.numMines = numMines;

        grid = new Cell[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new Cell();
            }
        }
        
        placeMines();

        calculateAdjacentMines();
    }

   
    private void placeMines() {
        Random random = new Random();
        int minesPlaced = 0;

        while (minesPlaced < numMines) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);

            if (!grid[row][col].isMine()) {
                grid[row][col].setMine(true);
                minesPlaced++;
            }
        }
    }

    // calculateAdjacentMines - za svaku ćeliju broji koliko mina ima okolo
    // Svaka ćelija ima do 8 susjeda (gore, dolje, lijevo, desno, i dijagonale)
    private void calculateAdjacentMines() {
        // Ovi nizovi predstavljaju 8 mogućih smjerova od ćelije (dx za red, dy za kolonu)
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1,  0,  1,-1, 1,-1, 0, 1};

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                // Ćelijama s minom ne trebamo računati susjede
                if (grid[row][col].isMine()) continue;

                int count = 0;
                // Prolazimo kroz svih 8 susjeda
                for (int d = 0; d < 8; d++) {
                    int newRow = row + dx[d];
                    int newCol = col + dy[d];

                    // Provjera da smo unutar granica table
                    if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
                        if (grid[newRow][newCol].isMine()) {
                            count++;
                        }
                    }
                }
                grid[row][col].setAdjacentMines(count);
            }
        }
    }

    // revealCell - otkriva ćeliju na zadatim koordinatama
    // Ako ćelija ima 0 susjednih mina, automatski otkriva susjede (kaskada)
    // Kaskada se radi iterativno pomoću BFS algoritma (ne rekurzivno!)
    public void revealCell(int row, int col) {
        // Ako su koordinate van table, ne radimo ništa
        if (row < 0 || row >= size || col < 0 || col >= size) return;

        // Ne otkrivamo već otkrivene ili označene ćelije
        if (grid[row][col].getState() != CellState.HIDDEN) return;

        // Otkrivamo ćeliju
        grid[row][col].setState(CellState.REVEALED);

        // Ako je mina - gotovo, nema kaskade
        if (grid[row][col].isMine()) return;

        // Ako nema susjednih mina - krenemo sa kaskadnim otkrivanjem (BFS)
        if (grid[row][col].getAdjacentMines() == 0) {
            // Koristimo naš vlastiti red za BFS
            CoordinateQueue queue = new CoordinateQueue();
            queue.enqueue(row, col);

            int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
            int[] dy = {-1,  0,  1,-1, 1,-1, 0, 1};

            // BFS petlja - obrađujemo sve dok ima koordinata u redu
            while (!queue.isEmpty()) {
                int[] current = queue.dequeue();
                int curRow = current[0];
                int curCol = current[1];

                // Provjeravamo svih 8 susjeda trenutne ćelije
                for (int d = 0; d < 8; d++) {
                    int newRow = curRow + dx[d];
                    int newCol = curCol + dy[d];

                    // Unutar granica i još skrivena?
                    if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
                        Cell neighbor = grid[newRow][newCol];
                        if (neighbor.getState() == CellState.HIDDEN && !neighbor.isMine()) {
                            neighbor.setState(CellState.REVEALED);
                            // Ako i ovaj sused nema mina okolo, dodajemo ga u red za dalji BFS
                            if (neighbor.getAdjacentMines() == 0) {
                                queue.enqueue(newRow, newCol);
                            }
                        }
                    }
                }
            }
        }
    }

    // getGameState - vraća trenutni ishod igre
    public GameOutcome getGameState() {
        // Prolazimo kroz sve ćelije
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Cell cell = grid[row][col];
                // Ako je mina otkrivena - poraz!
                if (cell.isMine() && cell.getState() == CellState.REVEALED) {
                    return GameOutcome.DEFEAT;
                }
            }
        }

        // Provjeravamo pobjedu: sve nemine ćelije moraju biti otkrivene
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Cell cell = grid[row][col];
                if (!cell.isMine() && cell.getState() != CellState.REVEALED) {
                    return GameOutcome.IN_PROGRESS;  // ima još skrivenih bezbednih ćelija
                }
            }
        }

        // Sve bezbjedne ćelije su otkrivene - pobjeda!
        return GameOutcome.VICTORY;
    }

    // Getter za veličinu table
    public int getSize() {
        return size;
    }

    // Getter za pristup ćeliji
    public Cell getCell(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Koordinate su van table!");
        }

        return grid[row][col];
    }
}
