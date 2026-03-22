package tictactoegame.players;

import tictactoegame.peices.PieceType;

public class Player {

    int id;
    String  name;
    PieceType playingIcon;

    public Player(int id, PieceType type){
        this.id = id;
        this.playingIcon = type;
    }

    public int getId(){
        return id;
    }

    void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public PieceType getPlayingIcon(){
        return playingIcon;
    }

}
