//GST and Discount Price Calculator — Input cost, discount %, GST %; output final price.
package com.chandu;

import java.util.Scanner;

public class GSTDiscountCalculator {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter Original Cost: ");
        double cost = sc.nextDouble();

        System.out.print("Enter Discount Percentage: ");
        double discount = sc.nextDouble();

        System.out.print("Enter GST Percentage: ");
        double gst = sc.nextDouble();

        double discountedPrice = cost - (cost * discount / 100);
        double finalPrice = discountedPrice + (discountedPrice * gst / 100);

        System.out.println("\n--- Price Breakdown ---");
        System.out.println("Original Cost: " + cost);
        System.out.println("After Discount: " + discountedPrice);
        System.out.println("Final Price after GST: " + finalPrice);

        sc.close();


	}

}
