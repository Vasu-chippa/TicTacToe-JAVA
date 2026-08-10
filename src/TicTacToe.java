import java.util.Scanner;

public class TicTacToe {
    private final Board board = new Board();
    private final User playerX;
    private final User playerO;
    private char currentMark = 'X';

    public TicTacToe(User playerX, User playerO) {
        this.playerX = playerX;
        this.playerO = playerO;
    }

    
    public void play(Scanner scanner) {
        board.reset();
        while (true) {
            System.out.println(board);
            int move = promptMove(scanner);
            board.place(move, currentMark);
            if (board.winner() != ' ' || board.full()) {
                break;
            }
            currentMark = currentMark == 'X' ? 'O' : 'X';
        }
        System.out.println(board);
        printResult();
    }

    private int promptMove(Scanner scanner) {
        User currentUser = currentMark == 'X' ? playerX : playerO;
        while (true) {
            System.out.print("Player " + currentUser.getName() + " (" + currentMark + ") enter position [1-9]: ");
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Invalid input");
                continue;
            }
            int position = scanner.nextInt();
            scanner.nextLine();
            if (board.cellEmpty(position)) {
                return position;
            }
            System.out.println("Cell is already taken or invalid");
        }
    }

    private void printResult() {
        char winner = board.winner();
        if (winner != ' ') {
            User winnerUser = winner == 'X' ? playerX : playerO;
            System.out.println("Winner " + winnerUser.getName());
        } else {
            System.out.println("Draw");
        }
    }
}
