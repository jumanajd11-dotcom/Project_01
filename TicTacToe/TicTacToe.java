import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("=======Welcome to tic tac toe game=======");
        int rounds = 0;
        do {
            System.out.print("How many rounds do you want to play? ");
            try {
                rounds = input.nextInt();
                if (rounds < 1) {
                    System.out.println("Please enter 1 or more.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!");
                input.next();
                rounds = 0;
            }
        } while (rounds < 1);

        playRounds(rounds);
    }

    public static void initBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = ' ';
            }
        }
    }

    public static void printBoard() {
        System.out.println();
        for (int row = 0; row < 3; row++) {
            System.out.println(" " + board[row][0] + " | " + board[row][1] + " | " + board[row][2]);
            if (row < 2) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }
    //Add playerMove with position validation
    public static void playerMove() {

        while (true) {
            System.out.println("Enter number from 1 to 9: ");
            int position;

            try {
                position = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!");
                input.nextLine();
                continue;
            }

            if (position < 1 || position > 9) {
                System.out.println("Invalid! Choose a number from 1 to 9.");
            } else {
                int row = (position - 1) / 3;
                int col = (position - 1) % 3;


                if (board[row][col] != ' ') {
                    System.out.println("This position is taken! Try again.");
                    continue;
                }
                board[row][col] = 'X';
                break;
            }
        }
    }
    //Add computerMove with random position
    public static void computerMove() {
        boolean valid = false;

        while (!valid) {
            int position = random.nextInt(9) + 1;
            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col] == ' ') {
                board[row][col] = 'O';
                valid = true;
                System.out.println("Computer chose position: " + position);
            }
        }
    }
    //Add checkWinner.
    public static boolean checkWinner(char symbol) {
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == symbol && board[row][1] == symbol && board[row][2] == symbol) {
                return true;
            }
        }
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == symbol && board[1][col] == symbol && board[2][col] == symbol) {
                return true;
            }
        }
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        return false;
    }

    //Add isBoardFull.
    public static boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    //Add playRound game loop
    public static char playRound() {
        initBoard();
        printBoard();

        while (true) {
            playerMove();
            printBoard();
            if (checkWinner('X')) {
                System.out.println("You win! \uD83C\uDF89");
                return 'X';
            }
            if (isBoardFull()) {
                System.out.println("It's a draw! \uD83E\uDD1D");
                return 'D';
            }

            computerMove();
            printBoard();

            if (checkWinner('O')) {
                System.out.println("Computer wins! \uD83D\uDCBB");
                return 'O';
            }
        }
    }
    //Plays the given number of rounds.
    public static void playRounds(int rounds) {
        int playerScore = 0;
        int computerScore = 0;
        int draws = 0;

        for (int round = 1; round <= rounds; round++) {
            System.out.println("===== Round " + round + " of " + rounds + " =====");
            char result = playRound();

            switch (result) {
                case 'X':
                    playerScore++;
                    break;
                case 'O':
                    computerScore++;
                    break;
                case 'D':
                    draws++;
            }

            System.out.println("Score: You: " + playerScore
                    + " | Computer: " + computerScore
                    + " | Draws: " + draws);
        }
        System.out.println("===== Final Result =====");
        if (playerScore > computerScore) {
            System.out.println("You are the champion! \uD83C\uDFC6");
        } else if (computerScore > playerScore) {
            System.out.println("Computer is the champion! \uD83C\uDFC6");
        } else {
            System.out.println("No winner, it's a tie! ⚖\uFE0F");
        }

    }
}
