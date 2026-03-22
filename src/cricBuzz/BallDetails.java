package cricBuzz;

import java.util.ArrayList;
import java.util.List;
 
public class BallDetails {

    int ballNumber;
    BallType ballType;
    RunType runType;
    Player playedBy;
    Player bowledBy;
    List<ScoreUpdater> scoreUpdaters;
    Wicket wicket;
    Over over;

    BallDetails(int ballNumber, BattingScoreUpdater battingScoreUpdater , BowlingScoreUpdater bowlingScoreUpdater,Over over){
        this.ballNumber = ballNumber;
        scoreUpdaters = new ArrayList<>();
        scoreUpdaters.add(battingScoreUpdater);
        scoreUpdaters.add(bowlingScoreUpdater);
        this.over = over;
    }

    void deliverBall(Team bowlingTeam , Team batingTeam){
        playedBy = batingTeam.battingController.striker;
        bowledBy = bowlingTeam.bowlingController.currentBowler;

        if(isWicketTaken()){
            wicket = new Wicket(bowledBy , playedBy , over ,this);
            batingTeam.battingController.updateAfterWicket();
            System.out.println("Wicket down!!!!  taken by "+bowledBy.playerDetail.name+"Player out  "+playedBy.playerDetail.name);
        }else{
            runType = getRunType();
            ballType = BallType.Normal;
            System.out.println(runType + " hit by Player "+playedBy.playerDetail.name);
            if(runType==RunType.One||runType == RunType.Three){
                System.out.println("Strike has been changed");
                batingTeam.battingController.switchStriker();
            }

        }

        notifyUpdater();

    }


    private RunType getRunType(){
        double val =  Math.random();
        if(val<0.2){
            return RunType.One;
        } else if (val<0.5) {
            return RunType.Two;
        }else if(val<0.6){
            return RunType.Three;
        } else if (val<0.7) {
            return RunType.Four;
        }else{
            return RunType.Six;
        }
    }

    private boolean isWicketTaken(){
        double val = Math.random();
        return val < 0.2;
    }

    private void notifyUpdater(){
        for(ScoreUpdater obj : scoreUpdaters){
            obj.updateScore(this);
        }
    }

}
