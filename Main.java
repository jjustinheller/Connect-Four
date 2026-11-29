import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    void main() {

        Scanner in = new Scanner(System.in);
        String symbol = "";
        int turn = 0;
        int curPieces = 0;
        String[][] board = new String[6][7];
        int column = 0;
        boolean winner = false;
        String playAgain = "y";

        //setting up board and game
        System.out.println("Welcome to Connect Four!");

        //shows history of past games
        String viewStats = IO.readln("Do you want to view game history (y/n)\n");
        if (viewStats.equals("y")) {
            printHistory();
        }

        String name1 = IO.readln("What is player 1 name ");
        String name2 = IO.readln("What is player 2 name ");

        //Keeps playing new games until the user says no
        while (playAgain.equals("y")) {
            symbol = "";
            turn = 0;
            curPieces = 0;
            winner = false;

             PrintWriter pw = null;
            try {
                //appends each result to the end of the text file
                pw = new PrintWriter(new FileOutputStream("out.txt", true));

            } catch (FileNotFoundException e) {
                IO.println("Could not open file");
                return;
            }

            pw.println("Player 1 (X): " + name1);
            pw.println("Player 2 (O): " + name2);



            IO.println("1 2 3 4 5 6 7");

            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    board[i][j] = ".";
                }

            }
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[0].length; j++) {
                    IO.print(board[i][j]);
                    if (j != board[0].length - 1) {
                        IO.print(" ");
                    }
                }
                IO.println();

            }
            // 42 pieces in a board so if that many have been placed, the board is full
            while (!winner && curPieces != 42) {

                if (turn == 0) {
                    symbol = "X";
                    System.out.println(name1 + " (X) - Choose a column:");
                    column = in.nextInt();
                    while (!(validMove(board, column))) {
                        
                        System.out.println("Invalid Column");
                        System.out.println("Player 1 (X) - Choose a column:");
                        column = in.nextInt();
                    }
                    
                } else {
                    symbol = "O";
                    System.out.println(name2 + " (O) - Choose a column:");
                    column = in.nextInt();
                    while (!(validMove(board, column))) {
                        
                        System.out.println("Invalid Column");
                        System.out.println("Player 2 (O) - Choose a column:");
                        column = in.nextInt();
                    }
                    

                }
                for (int i = board.length - 1; i >= 0; i--) {
                    if (board[i][column - 1].equals(".")) {
                        board[i][column - 1] = symbol;
                        break;
                    }
                }
                curPieces++;
                IO.println("1 2 3 4 5 6 7");
                for (int i = 0; i < board.length; i++) {
                    for (int j = 0; j < board[0].length; j++) {
                        IO.print(board[i][j]);
                        if (j != board[0].length - 1) {
                            IO.print(" ");
                        }
                    }
                    IO.println();

                }
                winner = checkForWinner(board, symbol);
                if (winner) {
                    if (turn == 0) {
                        IO.println(name1 + " Wins!");
                        pw.println("Winner: " + name1);
                    }
                    else {
                        IO.println(name2 + " Wins!");
                        pw.println("Winner: " + name2);
                    }
                    

                } else {
                    turn = (turn + 1) % 2;


                }


            }
            if (!winner) {
                IO.println("Game Ends in a Draw!");
                pw.println("Result: Draw");
            }

            pw.println("------------------");
            pw.close();
        
            playAgain = IO.readln("Do you want to play again(y/n)\n");
        }

        
    }
    
    //checks to see if the move is valid
     public boolean validMove(String[][]board, int column) {
        if (0 >= column || column > 7) {
            return false;
        }
        return board[0][column - 1].equals(".");

    }
    //checks to see if someone has won
    public boolean checkForWinner(String[][] board, String symbol) {
        //checks horizontal winner
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c <= board[0].length - 4; c++) {
                if (board[r][c].equals(symbol) && board[r][c + 1].equals(symbol)
                    && board[r][c + 2].equals(symbol) && board[r][c + 3].equals(symbol)) {
                    return true;
                }

            }
                
        }
        //checks vertical winner
        for (int r = 0; r <= board.length - 4; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (board[r][c].equals(symbol) && board[r + 1][c].equals(symbol)
                    && board[r + 2][c].equals(symbol) && board[r + 3][c].equals(symbol)) {
                    return true;
                }

            }
                
        }
        //checks down right diagonal
        for (int r = 0; r <= board.length - 4; r++) {
            for (int c = 0; c <= board[0].length - 4; c++) {
                if (board[r][c].equals(symbol) && board[r + 1][c + 1].equals(symbol)
                    && board[r + 2][c + 2].equals(symbol) && board[r + 3][c + 3].equals(symbol)) {
                    return true;
                }

            }
                
        }
        //checks up right diagonal
        for (int r = 0; r <= board.length - 4; r++) {
            for (int c = 3; c < board[0].length; c++) {
                if (board[r][c].equals(symbol) && board[r + 1][c - 1].equals(symbol)
                    && board[r + 2][c - 2].equals(symbol) && board[r + 3][c - 3].equals(symbol)) {
                    return true;
                }

            }
                
        }
        return false;
    }

    //reads through text file history and prints both the players and the result from each game
    public void printHistory () {
        int game = 1;

        try {
            BufferedReader br = new BufferedReader(new FileReader("out.txt"));
            String line = br.readLine();

            //reads through entire text file
            while (line != null) {
                String[] splitLine = line.split(" ");

                if (splitLine[0].equals("Player")) {
                    if (splitLine[1].equals("1")) {
                        IO.println("Game " + game);

                    }
                    IO.println(line);

                } else if (splitLine[0].equals("Winner:") || splitLine[0].equals("Result:")) {
                    IO.println(line);
                    IO.println();
                    game++;
                }


                line = br.readLine();

            }

            br.close();

            if (game == 1) {
                IO.println("No games played yet");
            }
        } catch(IOException e) {
            IO.println("No games played yet");
        }
    }
}
         
