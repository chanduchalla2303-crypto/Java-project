//BMICalculator 
package com.chandu;

import java.util.Scanner;

public class BMICalculator {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter Weight (in kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter Height (in meters): ");
        double height = sc.nextDouble();

        double bmi = weight / (height * height);

        System.out.println("\nYour BMI = " + bmi);

        sc.close();

	}

}
