public class Board {
    private final char[][] grid = new char[3][3];

    public Board() {
        reset();
    }

    public void reset() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = ' ';
            }
        }
    }

    public boolean place(int position, char mark) {
        if (position < 1 || position > 9) {
            return false;
        }
        int index = position - 1;
        int row = index / 3;
        int col = index % 3;
        if (grid[row][col] != ' ') {
            return false;
        }
        grid[row][col] = mark;
        return true;
    }

    public boolean cellEmpty(int position) {
        if (position < 1 || position > 9) {
            return false;
        }
        int index = position - 1;
        int row = index / 3;
        int col = index % 3;
        return grid[row][col] == ' ';
    }

    public boolean full() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (grid[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public char winner() {
        for (int row = 0; row < 3; row++) {
            char mark = lineWinner(grid[row][0], grid[row][1], grid[row][2]);
            if (mark != ' ') {
                return mark;
            }
        }
        for (int col = 0; col < 3; col++) {
            char mark = lineWinner(grid[0][col], grid[1][col], grid[2][col]);
            if (mark != ' ') {
                return mark;
            }
        }
        char mark = lineWinner(grid[0][0], grid[1][1], grid[2][2]);
        if (mark != ' ') {
            return mark;
        }
        return lineWinner(grid[0][2], grid[1][1], grid[2][0]);
    }

    private char lineWinner(char a, char b, char c) {
        return a == b && b == c && a != ' ' ? a : ' ';
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        for (int row = 0; row < 3; row++) {
            output.append(" ");
            for (int col = 0; col < 3; col++) {
                output.append(grid[row][col]);
                if (col < 2) {
                    output.append(" | ");
                }
            }
            output.append("\n");
            if (row < 2) {
                output.append("---+---+---\n");
            }
        }
        return output.toString();
    }
}
