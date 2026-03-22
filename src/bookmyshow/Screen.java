package bookmyshow;

import java.util.ArrayList;

public class Screen {
    ArrayList<Seat>  allSeat= new ArrayList<>();
    int id;
    Screen(int id){
        this.id = id;
        initialize();
    }

    private void initialize(){
        for(int i=0;i<100;i++){
            if(i<30){
                allSeat.add(new Seat(i,SeatType.Silver));
            }

            if(i>=30 && i<70){
                allSeat.add(new Seat(i,SeatType.Gold));
            }
            if(i>=70){
                allSeat.add(new Seat(i,SeatType.Platinum));
            }
        }
    }
}
