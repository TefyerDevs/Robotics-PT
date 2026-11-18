package frc.robot;

import java.util.Arrays;
import java.util.Objects;

public class Main {

    public static int testMotorIndex = 0;


    public static void main(String... args) {

        Motor[] motors = new Motor[2];

        // LEFT FRONT
        motors[0] = new Motor.Builder()
                .setIsRunning(false)
                .setBrand("SparkMax")
                .setSpeed(100.0f)
                .build();
        motors[1] = new Motor.Builder()
                .setIsRunning(false)
                .setBrand("SparkMax")
                .setSpeed(100.0f)
                .build();

        for(Motor motor : motors) {
            motor.testMotor();
            testMotorIndex++;
        }



    }

}
