import java.util.Scanner;

class TicTacToe {
    static char[][] board;

    public TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    // Initialize board with spaces
    void initBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Display the board
    void dispBoard() {
        System.out.println("\n-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Place mark on board
    void placeMark(int row, int col, char mark) {
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {
            if (board[row][col] == ' ') {
                board[row][col] = mark;
            } else {
                System.out.println("⚠️ That position is already taken!");
            }
        } else {
            System.out.println("❌ Invalid position!");
        }
    }

    // Check row win
    boolean checkRowWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }
        }
        return false;
    }

    // Check column win
    boolean checkColumnWin() {
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) {
                return true;
            }
        }
        return false;
    }

    // Check diagonal win
    boolean checkDiagWin() {
        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2])
            return true;

        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0])
            return true;

        return false;
    }

    // Check for draw
    boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }
}

// Represents a player
class HumanPlayer {
    String name;
    char mark;
    Scanner scan = new Scanner(System.in);

    HumanPlayer(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    void makeMove() {
        int row, col;
        while (true) {
            System.out.println(name + ", enter row and column (0, 1, or 2): ");
            row = scan.nextInt();
            col = scan.nextInt();

            if (isValidMove(row, col)) {
                TicTacToe.board[row][col] = mark;
                break;
            } else {
                System.out.println("❌ Invalid move! Try again.");
            }
        }
    }

    boolean isValidMove(int row, int col) {
        return (row >= 0 && row <= 2 && col >= 0 && col <= 2 && TicTacToe.board[row][col] == ' ');
    }
}

// Game launcher
public class Launchgame {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter name for Player 1 (X): ");
        String p1 = scan.nextLine();

        System.out.println("Enter name for Player 2 (O): ");
        String p2 = scan.nextLine();

        HumanPlayer player1 = new HumanPlayer(p1, 'X');
        HumanPlayer player2 = new HumanPlayer(p2, 'O');
        TicTacToe t = new TicTacToe();

        HumanPlayer currentPlayer = player1;

        System.out.println("\n🎮 Game Start!");
        t.dispBoard();

        while (true) {
            System.out.println("\n👉 " + currentPlayer.name + "'s turn (" + currentPlayer.mark + ")");
            currentPlayer.makeMove();
            t.dispBoard();

            // Check win
            if (t.checkRowWin() || t.checkColumnWin() || t.checkDiagWin()) {
                System.out.println("🏆 " + currentPlayer.name + " wins!");
                break;
            }
            // Check draw
            else if (t.isDraw()) {
                System.out.println("🤝 It's a draw!");
                break;
            }

            // Switch turn
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }

        scan.close();
    }
}
