package com.pluralsight;

public class Employee {
    private int employeeId;
    private String name, department;
    private double payRate, hoursWorked;
    private double startTime;
    private boolean isClockedIn;

    public Employee(int employeeId, String name, String department, double payRate, double hoursWorked) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.payRate = payRate;
        this.hoursWorked = hoursWorked;
        this.isClockedIn = false;  // start off not clocked in
        this.startTime = 0.0;
    }

    public double getTotalPay() {
        double regularPay = this.payRate * this.getRegularHours();
        double overtimePay = (this.payRate * 1.5) * this.getOvertimeHours();
        return regularPay + overtimePay;
    }

    // Will return 40 or less, based on their hours worked
    public double getRegularHours() {
        if (this.hoursWorked <= 40) {
            return this.hoursWorked;
        } else {
            return 40;
        }
    }

    // Will return hours worked over 40
    public double getOvertimeHours() {
        if (this.hoursWorked > 40) {
            return this.hoursWorked - 40;
        } else {
            return 0;
        }
    }

    public void punchIn(double time) {
        if (!isClockedIn) {
            this.startTime = time;
            this.isClockedIn = true;
            System.out.println(name + " punched in at " + time + " hours.");
        } else {
            System.out.println(name + " is already punched in.");
        }
    }

    public void punchOut(double time) {
        if (isClockedIn) {
            double worked = time - this.startTime;
            this.hoursWorked += worked;
            this.isClockedIn = false;
            System.out.println(name + " punched out at " + time + " hours. Worked " + worked + " hours this shift.");
        } else {
            System.out.println(name + " is not currently punched in.");
        }
    }
}
