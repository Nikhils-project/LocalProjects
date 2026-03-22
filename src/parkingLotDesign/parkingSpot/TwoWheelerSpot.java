package parkingLotDesign.parkingSpot;

public class TwoWheelerSpot extends ParkingSpot{

    public TwoWheelerSpot(int id){
        isEmpty = true;
        price = 50;
        super.id = id;
    }

    @Override
    int calculatePrice(int time) {
        return time*price;
    }
}
