package workshop9.question1;

/**
 * Write a description of class VehicleApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VehicleApp {
    public static void main(String[] args) {
        Car car = new Car(1, "Toyota", 2000000, 4, "Petrol");
        Bike bike = new Bike(2, "Honda", 150000, 150);

        System.out.println("--- Car Details ---");
        car.displayVehicleInfo();
        System.out.println("Tax: Rs. " + car.calculateTax());
        System.out.println("Final Price: Rs. " + car.calculateFinalPrice());

        System.out.println("\n--- Bike Details ---");
        bike.displayVehicleInfo();
        System.out.println("Tax: Rs. " + bike.calculateTax());
        System.out.println("Final Price: Rs. " + bike.calculateFinalPrice());
    }
}
