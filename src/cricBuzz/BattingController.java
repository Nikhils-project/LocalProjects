package cricBuzz;

import java.util.Queue;

public class BattingController {

    Queue<Player> batsman;
    Player striker;
    Player nonStriker;

    BattingController(Queue<Player> players){
        this.batsman = players;
        initialize();
    }

    public void initialize(){

        if(batsman.size()<2){
            return;
        }
        striker = batsman.poll();
        nonStriker = batsman.poll();
    }

    public void switchStriker(){
        Player temp = striker;
        striker = nonStriker;
        nonStriker = temp;
    }

    public void updateAfterWicket(){
        if(batsman.isEmpty()){
            System.out.println("All batsman are out");
            return;
        }
        striker = batsman.poll();
    }
}
