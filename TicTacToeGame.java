import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class TicTacToeGame {
    public void printBoard(List<List<String>> board) {
        System.out.println("|---|---|---| ");
        System.out.println("| " + board.get(0).get(0) + " | " + board.get(0).get(1) + " | " + board.get(0).get(2) + " | ");
        System.out.println("|-----------| ");
        System.out.println("| " + board.get(1).get(0) + " | " + board.get(1).get(1) + " | " + board.get(1).get(2) + " | ");
        System.out.println("|-----------| ");
        System.out.println("| " + board.get(2).get(0) + " | " + board.get(2).get(1) + " | " + board.get(2).get(2) + " | ");
        System.out.println("|---|---|---| ");
    }

    public void insertSymbolAtPosition(List<List<String>> board, int pos, String symbol) {
        if (Objects.equals(symbol, "x") || Objects.equals(symbol, "0")) {
            for (int i = 0; i < board.size(); i++) {
                for (int j = 0; j < board.get(i).size(); j++) {
                    if (board.get(i).get(j).equals(String.valueOf(pos))) {
                        board.get(i).set(j, symbol);
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("symbol is wrong");
        }
    }

    public boolean checkWinning(List<List<String>> board) {
        //row check
        for (List<String> row : board) {
            if (row.get(0).equals(row.get(1)) && row.get(1).equals(row.get(2))) {
                return true;
            }
        }
        //column check
        for (int i = 0; i < board.size(); i++) {
            if (board.get(0).get(i).equals(board.get(1).get(i)) && board.get(1).get(i).equals(board.get(2).get(i))) {
                return true;
            }
        }
        //diagonal check
        if (board.get(0).get(0).equals(board.get(1).get(1)) && board.get(1).get(1).equals(board.get(2).get(2))) {
            return true;
        }
        if (board.get(2).get(0).equals(board.get(1).get(1)) && board.get(1).get(1).equals(board.get(0).get(2))) {
            return true;
        }
        return false;
    }

    public boolean isDraw(List<List<String>> board) {
        for (List<String> row : board) {
            for (String cel : row) {
                if (!cel.equals("x") && !cel.equals("0")) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        List<List<String>> board = new ArrayList<>();
        List<String> list = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            list.add(String.valueOf(i));
            if (i == 3 || i == 6 || i == 9) {
                board.add(list);
                list = new ArrayList<>();
            }
        }
        TicTacToeGame game = new TicTacToeGame();
        game.printBoard(board);
        String currentSymbol = "x";
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Please enter the place you want to insert for " + currentSymbol);
            int place = scanner.nextInt();
            game.insertSymbolAtPosition(board, place, currentSymbol);
            game.printBoard(board);
            if (game.checkWinning(board)) {
                System.out.println("Congratulations");
                System.out.println(currentSymbol + " is won");
                break;
            }
            if (game.isDraw(board)) {
                System.out.println("game is draw please play again");
                break;
            }
            currentSymbol = currentSymbol.equals("x") ? "0" : "x";
        }
    }
}
