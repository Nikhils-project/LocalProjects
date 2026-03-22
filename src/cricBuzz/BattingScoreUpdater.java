package cricBuzz;

public class BattingScoreUpdater implements ScoreUpdater{
    @Override
    public void updateScore(BallDetails ballDetails) {
        if(ballDetails.wicket!=null){
            ballDetails.playedBy.battingScoreCard.updateRun(ballDetails.runType);
        }

    }
}
