abstract class Rental {
   Vehicle vehicle;
   String rentalName;

    public Rental(Vehicle vehicle, String rentalName) {
        this.vehicle = vehicle;
        this.rentalName = rentalName;
    }

    public  void printReceipt(){
       System.out.println( vehicle.model +" "+ rentalName);
   };
   abstract void processRental( Rental rental);
}
