package cricBuzz;

public class Player {

    PersonalDetail playerDetail;
    PlayerType playerType;
    BowlingScareCard bowlingScareCard;
    BattingScoreCard battingScoreCard;

    Player(PersonalDetail detail , PlayerType type){
        playerDetail = detail;
        playerType = type;
        this.bowlingScareCard = new BowlingScareCard();
        this.battingScoreCard = new BattingScoreCard();
    }
}
