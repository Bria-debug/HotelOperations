package com.pluralsight;

public class HotelOperations {
    public static void main(String[] args) {
        Employee emp = new Employee(1, "Bria", "Front Desk", 20.0, 0);
        emp.punchIn(9.0);
        emp.punchOut(17.5);
        System.out.println("Total hours worked: " + emp.getRegularHours());
        System.out.println("Total pay: $" + emp.getTotalPay());
    }
    }




