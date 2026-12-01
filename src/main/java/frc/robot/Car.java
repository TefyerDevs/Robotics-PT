package frc.robot;

public class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car started.");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped.");
    }

    void honk() {
        System.out.println("Car: Beep Beep!");
    }

}
