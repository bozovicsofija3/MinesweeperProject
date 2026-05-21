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
	
    private void calculateAdjacentMines() {
       
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1,  0,  1,-1, 1,-1, 0, 1};

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                
                if (grid[row][col].isMine()) continue;

                int count = 0;
               
                for (int d = 0; d < 8; d++) {
                    int newRow = row + dx[d];
                    int newCol = col + dy[d];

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

    public void revealCell(int row, int col) {
      
        if (row < 0 || row >= size || col < 0 || col >= size) return;

        if (grid[row][col].getState() != CellState.HIDDEN) return;

        grid[row][col].setState(CellState.REVEALED);

        if (grid[row][col].isMine()) return;

        if (grid[row][col].getAdjacentMines() == 0) {

            CoordinateQueue queue = new CoordinateQueue();
            queue.enqueue(row, col);

            int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
            int[] dy = {-1,  0,  1,-1, 1,-1, 0, 1};

            while (!queue.isEmpty()) {
                int[] current = queue.dequeue();
                int curRow = current[0];
                int curCol = current[1];

                for (int d = 0; d < 8; d++) {
                    int newRow = curRow + dx[d];
                    int newCol = curCol + dy[d];

                    if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size) {
                        Cell neighbor = grid[newRow][newCol];
                        if (neighbor.getState() == CellState.HIDDEN && !neighbor.isMine()) {
                            neighbor.setState(CellState.REVEALED);
 
                            if (neighbor.getAdjacentMines() == 0) {
                                queue.enqueue(newRow, newCol);
                            }
                        }
                    }
                }
            }
        }
    }

    public GameOutcome getGameState() {
        
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Cell cell = grid[row][col];
               
                if (cell.isMine() && cell.getState() == CellState.REVEALED) {
                    return GameOutcome.DEFEAT;
                }
            }
        }

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Cell cell = grid[row][col];
                if (!cell.isMine() && cell.getState() != CellState.REVEALED) {
                    return GameOutcome.IN_PROGRESS;
                }
            }
        }

        return GameOutcome.VICTORY;
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Koordinate su van table!");
        }

        return grid[row][col];
    }
}
