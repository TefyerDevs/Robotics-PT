package frc.robot;

import lombok.Getter;

import java.util.Scanner;

@Getter
public class Motor {
    boolean isRunning;
    String brand;
    float speed;

    protected Motor(boolean isRunning, String brand, float speed) {
        this.isRunning = isRunning;
        this.brand = brand;
        this.speed = speed;
    }

    public void testMotor() {
        System.out.printf("=== Testing Motor %d ===", Main.testMotorIndex);

        System.out.printf("--- %s Motor Status ---\n", this.brand);
        System.out.printf("Status:%s\n", this.isRunning ? "RUNNING" : "STOPPED");
        System.out.printf("Speed: %.2f RPM\n", this.isRunning ? this.speed : 0.0f);

        System.out.println("----------------------------");

        if(!isRunning) {
            System.out.println("%s is currently stopped. Start the motor before setting the speed");
            // The {Scanner} class is used to detect keyboard input from the user.
            // In this case it is to block the running of the program until the user presses any key to continue.
            Scanner scanner = new Scanner(System.in);
            scanner.nextLine();
            isRunning = true;
            System.out.println("%s Motor Started.");
        }

        // RUNNING IS ALWAYS GOING TO BE TRUE AT THIS POINT, SO WE CAN JUST PRINT THE SPEED
        System.out.printf("--- %s Motor Status ---\n", this.brand);
        System.out.println("Status: RUNNING");
        System.out.printf("Speed: %.2f RPM\n", this.speed);

        System.out.println("----------------------------");

        isRunning = false;
        System.out.println("%s Motor Stopped.");

        // RUNNING IS ALWAYS GOING TO BE FALSE AT THIS POINT
        System.out.printf("--- %s Motor Status ---\n", this.brand);
        System.out.println("Status: STOPPED");
        System.out.printf("Speed: %.2f RPM\n", this.speed);


        System.out.println("----------------------------");
    }

    public static class Builder {
        private boolean isRunning;
        private String brand;
        private float speed;

        public Builder setIsRunning(boolean isRunning) {
            this.isRunning = isRunning;
            return this;
        }

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder setSpeed(float speed) {
            this.speed = speed;
            return this;
        }

        public Motor build() {
            return new Motor(isRunning, brand, speed);
        }
    }
}
