package cricBuzz;

import java.util.ArrayDeque;
import java.util.List;

public class Team {

    List<Player> inPlayingEleven;
    List<Player> onBench;
    BattingController battingController;
    BowlingController bowlingController;

    Team(List<Player> inPlayingEleven,List<Player> onBench, MatchType type){
        this.inPlayingEleven = inPlayingEleven;
        this.onBench = onBench;
        battingController = new BattingController(new ArrayDeque<>(inPlayingEleven));
        bowlingController =  new BowlingController(new ArrayDeque<>(inPlayingEleven),type);
    }
}
