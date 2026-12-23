public class Main {
    public static void main(String[] args) {

        // Create vehicles
        Car car = new Car("BMW", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2023, false);
        Truck truck = new Truck("Volvo", 2020, 15.5, 3);

        // Create a driver
        Driver driver1 = new Driver("Abay", "KZ12345");

        // Aggregation
        car.setDriver(driver1);
        truck.setDriver(driver1);

        // Composition
        motorcycle.createDriver("Ali", "KZ67890");

        // Create an array of vehicles
        Vehicle[] vehicles = {car, motorcycle, truck};

        // Display vehicle information
        System.out.println("===== VEHICLE MANAGEMENT SYSTEM =====");

        for (int i = 0; i < vehicles.length; i++) {

            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();

            System.out.println("------------------------------");
        }
    }
}