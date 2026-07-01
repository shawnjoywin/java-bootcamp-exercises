package oop;

/**
 * Exercise 23: Rectangle
 *
 * Problem:
 *   Build a Rectangle class that stores a length and a width and can tell you
 *   its area and perimeter. The dimensions must be positive numbers.
 *
 * Approach:
 *   Store length and width as fields set by the constructor.
 *   In the constructor, check that both values are positive; if not, print a
 *   message and fall back to a default size of 1 by 1 so we don't store bad data.
 *   area() returns length * width and perimeter() returns 2 * (length + width).
 *
 * Sample input / output:
 *   Input:  length = 5.0, width = 3.0
 *   Output: Rectangle: 5.0 x 3.0
 *           Area: 15.0
 *           Perimeter: 16.0
 */
public class Rectangle {

    // The two dimensions that describe the rectangle.
    private double length;
    private double width;

    // Constructor with validation so we never store a non-positive size.
    public Rectangle(double length, double width) {
        if (length > 0 && width > 0) {
            this.length = length;
            this.width = width;
        } else {
            // Bad input: warn the user and use a safe default of 1 x 1.
            System.out.println("Length and width must be positive. Using 1.0 x 1.0 instead.");
            this.length = 1.0;
            this.width = 1.0;
        }
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public static void main(String[] args) {
        // Hardcoded sample values for the rectangle.
        // (In a real program you could read these with a Scanner.)
        double length = 5.0;
        double width = 3.0;

        Rectangle rect = new Rectangle(length, width);

        System.out.println("Rectangle: " + rect.getLength() + " x " + rect.getWidth());
        System.out.println("Area: " + rect.area());
        System.out.println("Perimeter: " + rect.perimeter());
    }
}
