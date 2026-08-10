import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name for player X: ");
        User playerX = new User(sc.nextLine().trim(), "");
        System.out.print("Enter name for player O: ");
        User playerO = new User(sc.nextLine().trim(), "");
        TicTacToe game = new TicTacToe(playerX, playerO);
        game.play(sc);
        sc.close();
    }
}
