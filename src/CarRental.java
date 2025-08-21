public class CarRental  extends  Rental implements SecureRental{

    public CarRental(Vehicle vehicle,String retalName) {
        super(vehicle,retalName);

    }

    @Override
    public void processRental(Rental rental){
        System.out.println( rental .rentalName + " "+ "processed");
    }
}
