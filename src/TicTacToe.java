package TicTacToe;

import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] board = new char[3][3];

        // Ініціалізація порожнього поля
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '_';
            }
        }

        printBoard(board);
        char currentPlayer = 'X';

        while (true) {
            System.out.print("Enter the coordinates: ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ");

            if (parts.length != 2) {
                System.out.println("You should enter two numbers!");
                continue;
            }

            int row, col;
            try {
                row = Integer.parseInt(parts[0]) - 1; // рядок 0-2
                col = Integer.parseInt(parts[1]) - 1; // стовпець 0-2
            } catch (NumberFormatException e) {
                System.out.println("You should enter numbers!");
                continue;
            }

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            if (board[row][col] != '_') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            board[row][col] = currentPlayer;
            printBoard(board);

            String result = analyzeBoard(board);
            if (!result.equals("Game not finished")) {
                System.out.println(result);
                break;
            }

            // Зміна гравця
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    // Метод для друку поля
    public static void printBoard(char[][] board) {
        System.out.println("---------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print((board[i][j] == '_' ? ' ' : board[i][j]) + " ");
            }
            System.out.println("|");
        }
        System.out.println("---------");
    }

    // Метод для аналізу стану гри
    public static String analyzeBoard(char[][] board) {
        boolean xWins = checkWin(board, 'X');
        boolean oWins = checkWin(board, 'O');

        int xCount = 0;
        int oCount = 0;
        boolean hasEmpty = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 'X') xCount++;
                if (board[i][j] == 'O') oCount++;
                if (board[i][j] == '_') hasEmpty = true;
            }
        }

        if ((xWins && oWins) || (Math.abs(xCount - oCount) > 1)) return "Impossible";
        if (xWins) return "X wins";
        if (oWins) return "O wins";
        if (hasEmpty) return "Game not finished";
        return "Draw";
    }

    // Метод перевірки виграшу
    public static boolean checkWin(char[][] board, char player) {
        // Перевірка рядків і стовпців
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        // Перевірка діагоналей
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;

        return false;
    }
}
