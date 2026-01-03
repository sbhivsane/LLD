import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Game {

    static class Player{
        char ch;
        public Player(char ch) {
            this.ch = ch;
        }
    }

    static void main() {

        char[][] board = new char[3][3];
        Player p1 = new Player('X');
        Player p2 = new Player('O');

        // asuming player1 will start allways
        Deque<Player> playerQueue = new ArrayDeque<>();
        playerQueue.add(p1);
        playerQueue.add(p2);


        Scanner scan = new Scanner(System.in);
        for(int i=1;i<=9;i++){
            Player player = playerQueue.removeFirst();
            System.out.println(player.ch+" : Enter the row :");
            int r = scan.nextInt();
            System.out.println(player.ch+" : Enter the col :");
            int c = scan.nextInt();
            board[r][c] = player.ch;
            printBoard(board);
            if(checkWinner(board,player)){
                System.out.println(player.ch+" is winner :)");
                break;
            }
            playerQueue.addLast(player);

        }
        System.out.println("Game Draw :(");

    }

    private static boolean checkWinner(char[][] board,Player p){
        boolean isWinner= true;
        // check rowise winner
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(board[i][j]!=p.ch){
                    isWinner = false;
                }
            }
            if(isWinner) return true;
        }
        // check for column wise
        if(!isWinner){
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    if(board[j][i]!=p.ch){
                        isWinner = false;
                    }
                }
                if(isWinner) return true;
            }
        }
        // check diagonally
        if(!isWinner){
            for(int i=0;i<3;i++){
                    if(board[i][i]!=p.ch){
                        isWinner = false;
                    }
            }
        }
        // check anti diagonal
        if(!isWinner){
            int j =2;
            for(int i=0;i<3;i++){
                if(board[i][j]!=p.ch){
                    isWinner = false;
                }
                j--;
            }
        }

        return isWinner;
    }


    private static void printBoard(char[][] board){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print("| "+board[i][j]+" |");
            }
            System.out.println();
        }
    }




}
/*
 Question that i need to answer in next version
 1] how can i make the board configurable size
 2] how can i make player configurable for symbole to choice
 3] how can make start player configurable
 4] how can i optimize check winner method its taking (n sq , n sq , n,n tc)
 5] how can i check if all the moves on the board are made

* */