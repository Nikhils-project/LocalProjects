package cricBuzz;

import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class BowlingController {

    Deque<Player> bowlers;
    Player currentBowler;
    MatchType matchType;
    Map<Player, Integer> bowlerVsOver;
    int totalOver =0;

    BowlingController(Deque<Player> dequeue,MatchType type){
        bowlers = dequeue;
        matchType = type;
        bowlerVsOver = new HashMap<>();
        initialize();
    }

    private void initialize(){
        // I am assuming that either match type is t20 or oneDay Thanks
        totalOver = matchType == MatchType.T20?4:10;
        for(Player obj : bowlers){
            bowlerVsOver.put(obj , 0);
        }
        currentBowler = bowlers.poll();
        bowlers.addFirst(currentBowler);
        bowlerVsOver.put(currentBowler ,bowlerVsOver.get(currentBowler)+1);
    }

    public void updateCurrentBowler(){
        if(bowlerVsOver.get(currentBowler) < totalOver){
            bowlers.addFirst(currentBowler);
        }
        currentBowler = bowlers.poll();
        bowlerVsOver.put(currentBowler ,bowlerVsOver.get(currentBowler)+1);
    }

}
