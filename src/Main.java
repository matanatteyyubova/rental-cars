public class Main {
    public  static  void main(String[] args){
        Vehicle car = new Vehicle("2","kia");
        Vehicle bike = new Vehicle("3","yamaha");

        Rental carRental = new CarRental(car,"Car");
        Rental bikeRental= new BikeRental(bike,"Bike");

        carRental.printReceipt();
        bikeRental.printReceipt();

        carRental.processRental( carRental);
        bikeRental.processRental(bikeRental);

        checkSecure(carRental);
        checkSecure(bikeRental);
    }

    public static  void checkSecure(Rental rental){
        if(rental instanceof SecureRental){
            System.out.println(rental.getClass().getSimpleName() + " is secured");
        }else {
            System.out.println(rental.getClass().getSimpleName() + " is not secured");
        }
    }
}
