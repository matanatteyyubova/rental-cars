public class BikeRental extends Rental{

    public  BikeRental(Vehicle vehicle,String rentalName){
        super(vehicle,rentalName);
    }
    @Override
    public void processRental(Rental rental){
        System.out.println( rental .rentalName + " "+ "processed");
    }
}
