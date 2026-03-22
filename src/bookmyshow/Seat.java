package bookmyshow;

public class Seat {

    private final int id;
    private final SeatType type;
    private boolean booked;

    Seat(int number, SeatType type){
        id = number;
        this.type = type;
        booked = false;

    }

    public int getNumber(){
        return id;
    }

    public SeatType getType(){
        return type;
    }

    public boolean isBooked(){
        return booked;
    }

    public void bookedSeat(){
        booked=  true;
    }
}
