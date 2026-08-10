import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
        System.out.print("Player X name: ");
        String playerX = sc.nextLine().trim();
        System.out.print("Player O name: ");
        String playerO = sc.nextLine().trim();
        char turn = 'X';
        while (true) {
            printBoard(board);
            System.out.print("Move for " + (turn == 'X' ? playerX : playerO) + " (" + turn + "): ");
            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            int pos = sc.nextInt();
            if (pos < 1 || pos > 9 || board[pos - 1] == 'X' || board[pos - 1] == 'O') {
                continue;
            }
            board[pos - 1] = turn;
            if (winner(board, turn)) {
                printBoard(board);
                System.out.println("Winner " + (turn == 'X' ? playerX : playerO));
                break;
            }
            if (full(board)) {
                printBoard(board);
                System.out.println("Draw");
                break;
            }
            turn = turn == 'X' ? 'O' : 'X';
        }
        sc.close();
    }

    private static void printBoard(char[] board) {
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
    }

    private static boolean winner(char[] board, char mark) {
        int[][] lines = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
        for (int[] line : lines) {
            if (board[line[0]] == mark && board[line[1]] == mark && board[line[2]] == mark) {
                return true;
            }
        }
        return false;
    }

    private static boolean full(char[] board) {
        for (char cell : board) {
            if (cell != 'X' && cell != 'O') {
                return false;
            }
        }
        return true;
    }
}
