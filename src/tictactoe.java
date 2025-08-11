import java.util.Scanner;
public class tictactoe {
    public static void printboard(char[][] board){
        for (int row = 0; row < board.length; row++) { // Row
            for (int col = 0; col < board[row].length; col++) { // Column
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
    public static boolean won(char[][] board, char player){
        // Check Rows
        for (int row = 0; row < board.length; row++) { // Row
            if(board[row][0] == player && board[row][1] == player &&board[row][2] == player){
                return true;
            }
        }
        // Check Cols
        for (int col = 0; col < board[0].length; col++) { // Column
            if(board[0][col] == player && board[1][col] == player && board[2][col] == player){
                return true;
            }
        }
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player){
            return true;
        }
        if(board[0][2] == player && board[1][1] == player && board[2][0] == player){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        char[][] board = new char[3][3];
        for (int row = 0; row < board.length; row++) { // Row
            for (int col = 0; col < board[row].length; col++) { // Column
                board[row][col] = '0';
            }
        }

        char player = 'X';
        boolean gameOver = false;

        Scanner sc  = new Scanner(System.in);
        while(!gameOver){
            printboard(board);
            System.out.println("Player" + player + " Enter : ");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if(board[row][col] == '0'){
                board[row][col] = player;
                gameOver = won(board,player);
                if(gameOver){
                    System.out.println("Player" + player + " Game Has Over :)");
                }else{
                    if(player == 'X'){
                        player = 'O';
                    }else{
                        player = 'X';
                    }
                }
            }else{
                System.out.println("Invalid Move!!!");
            }
        }
        printboard(board);
    }
}
