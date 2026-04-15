import java.util.Scanner;

class Payroll {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Employee details
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine(); // clear buffer

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        // Calculations
        double hra = basic * 0.10;   // 10% HRA
        double da = basic * 0.05;    // 5% DA
        double pf = basic * 0.08;    // 8% PF deduction
        double tax = basic * 0.05;   // 5% tax

        double netSalary = basic + hra + da - pf - tax;

        // Display Payslip
        System.out.println("\n------ PAYSLIP ------");
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("PF Deduction: " + pf);
        System.out.println("Tax Deduction: " + tax);
        System.out.println("Net Salary: " + netSalary);
    }
}