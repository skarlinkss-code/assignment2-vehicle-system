public abstract class Vehicle {

    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Aggregation
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Composition
    public void createDriver(String name, String licenseNumber) {
        this.driver = new Driver(name, licenseNumber);
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);

        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned.");
        }
    }
}