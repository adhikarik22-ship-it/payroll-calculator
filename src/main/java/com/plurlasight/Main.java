package com.plurlasight;

import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter name of the employee");

        String name = scanner.nextLine();

        System.out.println("Enter hours worked");

        double hoursWorked = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter pay rate");

        double payRate = Double.parseDouble(scanner.nextLine());

        double grosspay = hoursWorked * payRate;

        System.out.println("Employee:" + name + "'s Gross pay is $" + grosspay);



    }
}