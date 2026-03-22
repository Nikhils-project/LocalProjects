package tictactoegame.board;

import tictactoegame.peices.PieceType;

import java.util.ArrayList;

public class Board {

    public PieceType[][] board;
    int size =0;

    public Board(int size){
        this.size = size;
        board = new PieceType[size][size];
    }

    public ArrayList<Integer> findAvailableSlot(){

        ArrayList<Integer> result = new ArrayList<>();

        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j] == null){
                    result.add(i*size+j);
                }
            }
        }

        return result;
    }



}
