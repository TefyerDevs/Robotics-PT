package frc.robot;

import lombok.Getter;
import lombok.Setter;

public class Employee {
    public static String CompanyName = "ATechnologicalCorp";

    @Getter
    @Setter
    private int employeeId;
    @Getter
    @Setter
    private long salary;

    private StringBuilder logMessages;

    public Employee(int employeeId, long salary) {
        this.employeeId = employeeId;
        this.salary = salary;
        this.logMessages = new StringBuilder();
    }

    public void log(String message) {
        logMessages.append(message).append("\n");
    }
    
    public void sendLog(){
        System.out.print("Log Messages:"+logMessages.toString());

        System.out.println();
        System.out.println("--- SENDER INFO ---");
        
        System.out.print("Employee ID: "+employeeId+"\n");
        System.out.print("Employee Salary: "+salary+"\n");
        
    }
}
