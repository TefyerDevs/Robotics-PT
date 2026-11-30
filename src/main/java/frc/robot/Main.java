package frc.robot;

import java.util.Arrays;
import java.util.Objects;

public class Main {

    public static void main(String... args) {
        //student();
        employeePortal();


    }

    private static void employeePortal() {
        Employee employee = new Employee( 12345, 75000);
        employee.log("Employee logged in.");
        employee.log("Employee performed an action.");
        employee.sendLog();
    }

    private static void student() {
        Student[] students = new Student[]{
                new Student("Alice", 20, 88,92,95),
                new Student("Bob", 22, 76,81),
                new Student("Charlie", 19, 90,85,89,94)
        };

        for(Student student : students) {
            System.out.println(student);
        }
    }

}
