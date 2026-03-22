package cricBuzz;

public class Wicket {
    Player takenBy;
    Player batsman;
    Over over;
    BallDetails details;

    Wicket(Player takenBy , Player batsman , Over over , BallDetails details){
        this.takenBy = takenBy;
        this.batsman = batsman;
        this.over = over;
        this.details = details;
    }
}
