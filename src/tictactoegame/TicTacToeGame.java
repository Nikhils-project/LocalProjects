package tictactoegame;

import tictactoegame.board.Board;
import tictactoegame.peices.PieceType;
import tictactoegame.players.Player;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class TicTacToeGame {

    Deque<Player> players;
    Board board;

    TicTacToeGame(int boardSize){
        initialize(boardSize);
    }

    private void initialize(int boardSize){

        players = new LinkedList<>();
        players.add(new Player(0, PieceType.O));
        players.add(new Player(1,PieceType.X));

        board = new Board(boardSize);
    }

    public void startGame(){

        boolean winnerFound = false;

        while (!winnerFound){
            Player current = players.poll();
            if(current==null){
                System.out.println("Some exception occurs please try again letter");
                break;
            }
            ArrayList<Integer> findAvailableSlot = board.findAvailableSlot();
            int numberOfAvailableSlot = findAvailableSlot.size();
            if(numberOfAvailableSlot==0){
                System.out.println("Match has been tie");
                winnerFound = true;
                continue;
            }
            int m = board.board.length;
            int n = board.board[0].length;
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(board.board[i][j]==null){
                        System.out.print(" |");
                    }else{
                        if(board.board[i][j]==PieceType.O){
                            System.out.print("O|");
                        }else{
                            System.out.print("X|");
                        }
                    }

                }

                System.out.println();
            }

            System.out.println("Enter the  row and col ");
            int x=-1,y=-1;
            Scanner sc = new Scanner(System.in);
            x = sc.nextInt();
            y= sc.nextInt();

            if(!checkForValidPosition(x,y)){
                players.addFirst(current);
                System.out.println("Enter the valid position");
                continue;
            }

            board.board[x][y] = current.getPlayingIcon();
            if(chekForWin()){
                System.out.println("player "+current.getId() + " has won whooooooooooo");
                winnerFound = true;
            }else {
                players.offer(current);
            }
        }

    }

    private boolean checkForValidPosition(int x , int y){

        return x >= 0 && y >= 0 && x < board.board.length && y < board.board[0].length && board.board[x][y] == null;
    }

    private boolean chekForWin(){


        // Refer n queen problem for checking this in O(1) time complexity
        // Thanks


        int m = board.board.length;
        int n = board.board[0].length;

        // check for row
        for(int i=0;i<m;i++){
            PieceType type = board.board[i][0];
            if(type == null){
                continue;
            }
            boolean found= false;
            for (int j=0;j<n;j++){
                if(type != board.board[i][j]){
                    found = true;
                    break;
                }
            }

            if(!found){
                return true;
            }

        }

        // check for column
        for(int i=0;i<n;i++){
            PieceType type = board.board[0][i];
            if(type == null){
                continue;
            }
            boolean found= false;
            for (int j=0;j<m;j++){
                if(type != board.board[j][i]){
                    found = true;
                    break;
                }
            }

            if(!found){
                return true;
            }

        }

        // check for digonal
        boolean found= false;
        PieceType type = board.board[0][0];
        for(int i=0;i<m;i++){
            if(board.board[i][i] ==null||board.board[i][i] != type){
                found = true;
                break;
            }
        }

        if(!found){
            return true;
        }

        found= false;

        type = board.board[m-1][m-1];
        for(int i=m-1;i>=0;i--){
            if(board.board[i][i] ==null||board.board[i][i] != type){
                found = true;
                break;
            }
        }

        return !found;
    }

}
