package minesweeper1;

import java.util.Random;

public class Player {

    private Board board;

    private MyLinkedList moveHistory;

    public Player(Board board) {
        this.board = board;
        this.moveHistory = new MyLinkedList();
    }

    public GameOutcome playTurn() {
        Random random = new Random();
        int size = board.getSize();

        int row, col;
        do {
            row = random.nextInt(size);
            col = random.nextInt(size);
        } while (board.getCell(row, col).getState() != CellState.HIDDEN);
       
        boolean isSafe = !board.getCell(row, col).isMine();

        board.revealCell(row, col);

        Move move = new Move(row, col, isSafe);
        moveHistory.insert(move);

        return board.getGameState();
    }

    public MyLinkedList getMoveHistory() {
        return moveHistory;
    }
}

