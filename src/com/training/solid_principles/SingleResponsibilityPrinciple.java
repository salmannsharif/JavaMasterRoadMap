package com.training.solid_principles;

/**
 * SOLID principle is a set of five object-oriented principle that used to write clean, maintainable, reusable and
 * loosely coupled code.
 *
 * SOLIDS Stands for :
 *
 * SRP - Single Responsibility Principle.
 * OCP- OPen Closed Principle.
 * LSP- Liskov Substitution Principle.
 * ISP - Interface Segregation Principle.
 * DIP - Dependency Inversion Principle.
 */

// SIP (Single Responsibility Principle) - This principle say's we should avoid multiple responsibility into a single class
    // Instead we can separate the work into multiple class

    class EmployeeService{
        // This class is responsible for employee related works not email.
    }

    class EmailService{
        // This class is only responsible for email related works not employee.
    }


public class SingleResponsibilityPrinciple {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();
        EmailService emailService = new EmailService();

    }
}
