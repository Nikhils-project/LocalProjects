package cricBuzz;

import java.util.List;

public class Match {

    Team battingTeam;
    Team bowlingTeam;
    Innings[] innings;
    MatchType type;

    Match(MatchType type , List<Player> battingTeamPlayer, List<Player> bowlingTeamPlayer){

        this.type = type;
        battingTeam = new Team(battingTeamPlayer,null,type);
        bowlingTeam = new Team(bowlingTeamPlayer , null, type);
        innings = new Innings[2];
        initialize();
    }

    private void initialize(){
        innings[0] = new Innings(battingTeam , bowlingTeam,type);
        innings[1] = new Innings(bowlingTeam,battingTeam,type);
    }

    void startInnings(){
        for(int i=0;i<2;i++){
            System.out.println(i+"  inning has been started");
            innings[i].startInnings(type);
        }
    }
}
