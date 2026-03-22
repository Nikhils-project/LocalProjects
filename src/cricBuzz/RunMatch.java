package cricBuzz;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

public class RunMatch {

    public static void main(String[] args){

        Player batting1 = new Player(new PersonalDetail("1",20),PlayerType.AllRounder);
        Player batting2 = new Player(new PersonalDetail("2",20),PlayerType.AllRounder);
        Player batting3 = new Player(new PersonalDetail("3",20),PlayerType.AllRounder);
        Player batting4 = new Player(new PersonalDetail("4",20),PlayerType.AllRounder);
        Player batting5 = new Player(new PersonalDetail("5",20),PlayerType.AllRounder);
        Player batting6 = new Player(new PersonalDetail("6",20),PlayerType.AllRounder);

        List<Player> battingPlayer = new ArrayList<>();
        battingPlayer.add(batting1);
        battingPlayer.add(batting2);
        battingPlayer.add(batting3);
        battingPlayer.add(batting4);
        battingPlayer.add(batting5);
        battingPlayer.add(batting6);

        Player bowling1 = new Player(new PersonalDetail("B1",20),PlayerType.AllRounder);
        Player bowling2 = new Player(new PersonalDetail("B2",20),PlayerType.AllRounder);
        Player bowling3 = new Player(new PersonalDetail("B3",20),PlayerType.AllRounder);
        Player bowling4 = new Player(new PersonalDetail("B4",20),PlayerType.AllRounder);
        Player bowling5 = new Player(new PersonalDetail("B5",20),PlayerType.AllRounder);
        Player bowling6 = new Player(new PersonalDetail("B6",20),PlayerType.AllRounder);

        List<Player> bowlingPlayers = new ArrayList<>();
        bowlingPlayers.add(bowling1);
        bowlingPlayers.add(bowling2);
        bowlingPlayers.add(bowling3);
        bowlingPlayers.add(bowling4);
        bowlingPlayers.add(bowling5);
        bowlingPlayers.add(bowling6);

        Match match = new Match(MatchType.T20,battingPlayer,bowlingPlayers);
        match.startInnings();

    }

}
