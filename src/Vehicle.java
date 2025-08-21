public class Vehicle {
    String id;
    String model;

    public Vehicle(String id, String model) {
        if(id.length() == 1 && model.matches("^[a-z]+$")){
            this.id = id;
            this.model = model;
        }else{
            throw new RuntimeException("Invalid id or model");
        }

    }
}
