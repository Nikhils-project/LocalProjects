package cricBuzz;

import java.util.ArrayList;
import java.util.List;

public class Innings {

    Team battingTeam;
    Team bowlingTeam;
    List<Over> allOver;
    BattingScoreUpdater battingScoreUpdater;
    BowlingScoreUpdater bowlingScoreUpdater;

    Innings(Team battingTeam , Team bowlingTeam , MatchType type){
        battingScoreUpdater = new BattingScoreUpdater();
        bowlingScoreUpdater = new BowlingScoreUpdater();
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        allOver = new ArrayList<>();
        initialize(type);
    }

    void initialize(MatchType type){
        int total = type == MatchType.OneDay?50:1;
        for(int i=1;i<=total;i++){
            allOver.add(new Over(i, battingTeam,bowlingTeam , battingScoreUpdater,bowlingScoreUpdater));
        }
    }

    void startInnings(MatchType type){

        for(Over obj : allOver){
            if(battingTeam.battingController.striker != null  && battingTeam.battingController.nonStriker!= null && bowlingTeam.bowlingController.currentBowler!=null){
                obj.startOver(type);
            }
        }

    }
}
