package frc.robot;

import java.util.Arrays;

public record Student(String name, int age, int... grades) {

    public Student {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        if (grades == null) {
            throw new IllegalArgumentException("Grades cannot be null");
        }
    }

    @Override
    public String toString() {
        StringBuilder formatted = new StringBuilder("Student %s, Age; %d\nGrades: ".formatted(name, age));
        for (int num : grades) {
            formatted.append(num).append(" ");
        }
        formatted.append("\n");
        return formatted.toString();
    }
}
