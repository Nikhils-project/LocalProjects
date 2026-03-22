package cricBuzz;

import java.util.List;

public class Over {

    int overNumber;
    List<BallDetails> allBalls;
    Team battingTeam;
    Team bowlingTeam;
    BattingScoreUpdater battingScoreUpdater;
    BowlingScoreUpdater bowlingScoreUpdater;

    Over(int overNumber, Team battingTeam , Team bowlingTeam, BattingScoreUpdater battingScoreUpdater , BowlingScoreUpdater bowlingScoreUpdater){
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        this.overNumber = overNumber;
        this.battingScoreUpdater = battingScoreUpdater;
        this.bowlingScoreUpdater = bowlingScoreUpdater;
    }

    void startOver(MatchType matchType){

        int totalOvers = matchType==MatchType.T20?1:10;
        for(int j=0;j<totalOvers;j++){
            int i=1;
            while(i<=6){
                BallDetails ballDetails = new BallDetails(i, battingScoreUpdater,bowlingScoreUpdater, this);
                ballDetails.deliverBall(bowlingTeam,battingTeam);
                i++;
            }
            battingTeam.battingController.switchStriker();
            bowlingTeam.bowlingController.updateCurrentBowler();
        }

    }

    
}
