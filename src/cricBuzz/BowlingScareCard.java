package cricBuzz;

public class BowlingScareCard {

    int totalRunProvided=0;
    int totalFourProvided=0;
    int totalSixProvided=0;
    int wicket=0;

    void updateRun(RunType type){
        if(type == RunType.One){
            totalRunProvided +=1;
        } else if (type==RunType.Two) {
            totalRunProvided+=2;
        } else if (type == RunType.Three) {
            totalRunProvided+=3;
        } else if (type == RunType.Four) {
            totalRunProvided+=4;
            totalFourProvided++;
        }else {
            totalRunProvided +=6;
            totalSixProvided++;
        }
    }

    void updateWicket(){
        wicket++;
    }
}
