package parkingLotDesign.parkingSpot;

public class FourWheeler extends ParkingSpot{

    public FourWheeler(int id){
        isEmpty= true;
        super.id =id;
        price = 100;
    }

    @Override
    int calculatePrice(int time) {
        return price*time;
    }
}
