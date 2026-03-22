package cricBuzz;

public class BattingScoreCard {

    int totalRun=0;
    int ballPlayed=0;
    int totalFour=0;
    int totalSix=0;

    void updateRun(RunType type){
        if(type == RunType.One){
            totalRun +=1;
        } else if (type==RunType.Two) {
            totalRun+=2;
        } else if (type == RunType.Three) {
            totalRun+=3;
        } else if (type == RunType.Four) {
            totalRun+=4;
            totalFour++;
        }else {
            totalRun +=6;
            totalSix++;
        }
        ballPlayed++;
    }
}
