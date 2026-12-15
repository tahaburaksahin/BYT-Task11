package ex6;

public class TicTacToe {

	public static final char EMPTY = '-';
	private static final int SQUARES = 9;
	private static final int NO_MOVE = -1;

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // rows
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // columns
			{ 0, 4, 8 }, { 2, 4, 6 }               // diagonals
	};

	private final String board;

	public TicTacToe(String board) {
		if (board == null || board.length() != SQUARES)
			throw new IllegalArgumentException("Board must have " + SQUARES + " squares");
		this.board = board;
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		return winningMove != NO_MOVE ? winningMove : firstEmptySquare();
	}

	public TicTacToe makeMove(int square, char player) {
		StringBuilder next = new StringBuilder(board);
		next.setCharAt(square, player);
		return new TicTacToe(next.toString());
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char owner = lineOwner(line);
			if (owner != EMPTY)
				return owner;
		}
		return EMPTY;
	}

	@Override
	public String toString() {
		return board;
	}

	private int findWinningMove(char player) {
		for (int square = 0; square < SQUARES; square++) {
			if (isEmpty(square) && makeMove(square, player).winner() == player)
				return square;
		}
		return NO_MOVE;
	}

	private int firstEmptySquare() {
		for (int square = 0; square < SQUARES; square++) {
			if (isEmpty(square))
				return square;
		}
		return NO_MOVE;
	}

	private boolean isEmpty(int square) {
		return board.charAt(square) == EMPTY;
	}

	/** The player who holds all three squares of the line, or EMPTY. */
	private char lineOwner(int[] line) {
		char first = board.charAt(line[0]);
		if (first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first)
			return first;
		return EMPTY;
	}
}
