package oop;

/**
 * Exercise 21: Car
 *
 * Problem:
 *   Build a simple Car class that knows its brand, model, year and current speed.
 *   The car can speed up, slow down (never below 0), and print out its details.
 *
 * Approach:
 *   Store brand, model, year and speed as fields. The constructor sets the first
 *   three and starts speed at 0. accelerate() adds to the speed and brake()
 *   subtracts from it, but we clamp speed so it can never become negative.
 *   displayInfo() prints all the details in a readable way.
 *
 * Sample input / output:
 *   Input:  new Car("Toyota", "Corolla", 2020), accelerate 50, accelerate 30, brake 20, brake 100
 *   Output:
 *     Car created: Toyota Corolla (2020), speed = 0 km/h
 *     Accelerated by 50. Speed is now 50 km/h
 *     Accelerated by 30. Speed is now 80 km/h
 *     Braked by 20. Speed is now 60 km/h
 *     Braked by 100. Speed is now 0 km/h
 *     --- Car Info ---
 *     Brand: Toyota
 *     Model: Corolla
 *     Year:  2020
 *     Speed: 0 km/h
 */
public class Car {

    // Fields that describe the car and its current state
    private String brand;
    private String model;
    private int year;
    private int speed;

    // Constructor sets brand/model/year. A new car is not moving, so speed = 0.
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.speed = 0;
    }

    // Speed up by the given amount. Ignore silly negative amounts.
    public void accelerate(int amount) {
        if (amount < 0) {
            System.out.println("Cannot accelerate by a negative amount.");
            return;
        }
        speed = speed + amount;
        System.out.println("Accelerated by " + amount + ". Speed is now " + speed + " km/h");
    }

    // Slow down by the given amount, but never let the speed drop below 0.
    public void brake(int amount) {
        if (amount < 0) {
            System.out.println("Cannot brake by a negative amount.");
            return;
        }
        speed = speed - amount;
        if (speed < 0) {
            speed = 0;
        }
        System.out.println("Braked by " + amount + ". Speed is now " + speed + " km/h");
    }

    // Print all the car details in a tidy block.
    public void displayInfo() {
        System.out.println("--- Car Info ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year:  " + year);
        System.out.println("Speed: " + speed + " km/h");
    }

    public static void main(String[] args) {
        // Hardcoded sample values so the program runs without any input.
        // (In a real program you could read these with a Scanner.)
        Car myCar = new Car("Toyota", "Corolla", 2020);
        System.out.println("Car created: " + myCar.brand + " " + myCar.model
                + " (" + myCar.year + "), speed = " + myCar.speed + " km/h");

        // Drive the car around a bit to see the speed change.
        myCar.accelerate(50);
        myCar.accelerate(30);
        myCar.brake(20);
        myCar.brake(100);   // braking too hard just stops at 0, it does not go negative

        // Finally, show the full details of the car.
        myCar.displayInfo();
    }
}
