package cricBuzz;

public class BowlingScoreUpdater implements ScoreUpdater{
    @Override
    public void updateScore(BallDetails ballDetails) {
        if(ballDetails.wicket!= null){
            ballDetails.bowledBy.bowlingScareCard.updateRun(ballDetails.runType);
        }else {
            ballDetails.bowledBy.bowlingScareCard.updateWicket();
        }

    }
}
