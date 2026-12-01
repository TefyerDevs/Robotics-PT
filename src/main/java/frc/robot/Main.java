package frc.robot;

import java.util.Arrays;
import java.util.Objects;

public class Main {

    public static void main(String... args) {

        Vehicle car = new Car();
        Vehicle bike = new Bike();


        car.start();
        bike.start();

        // INCREDIBLE UNSAFE CASTING. NO CHECKS. THIS IS BAD PRACTICE.
        // DO NOT DO THIS IN REAL LIFE FOR THE LOVE OF GOD.
        ((Car)car).honk();
        ((Bike)bike).ringBell();


        // you can do ^^^^^^ in a lot of ways.
        // a good idea of doing the String Prints is having a handler for the text printing.
        /*
        *  IN THE INTERFACE (Vehicle):
        *
        *  String getName();
        *
        *  void printVehicleAction(String action) {
        *    System.out.println(getName(); + ": " + action);
        *  }
        *
        *   IN EACH SEPERATE CLASS (Car, Bike):
        *
        * String getName() {
        *      return "Car" / "Bike";
        * }
        *
        *  void honk/ringBell() {
        *       printVehicleAction("Beep Beep!" / "Ring ring!");
        *  }
        * */
    }


}
