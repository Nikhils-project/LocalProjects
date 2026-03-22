package bookmyshow;

public class Show {

    private int id;
    private int startTime;
    private int endTime;
    private final Movie movie;
    Screen screen;


    Show(int id, int startTime , int endTime , Movie movie, Screen screen){
        this.id = id;
        this.startTime = startTime;
        this.endTime = endTime;
        this.movie = movie;
        this.screen = screen;
    }

    Movie getMovie(){
        return movie;
    }

    int getStartTime(){
        return startTime;
    }

    public boolean bookSeat(int seatNumber){
        if(screen.allSeat.get(seatNumber).isBooked()){
            return false;
        }

        screen.allSeat.get(seatNumber).bookedSeat();
        return true;
    }


}
