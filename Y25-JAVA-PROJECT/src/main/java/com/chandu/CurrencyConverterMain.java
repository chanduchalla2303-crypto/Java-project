//Currency Converter using Class and Methods
package com.chandu;
import java.util.Scanner; 

//Currency Converter Class 
class CurrencyConverter { 

 // Convert INR to USD 
 double inrToUsd(double inr) { 
     return inr / 83.0;  // approx rate 
 } 

 // Convert INR to EUR 
 double inrToEur(double inr) { 
     return inr / 90.0;   
 } 

 // Convert INR to GBP 
 double inrToGbp(double inr) { 
     return inr / 105.0; 
 } 
} 

public class CurrencyConverterMain {

	public static void main(String[] args) 
	{
		  try (Scanner sc = new Scanner(System.in)) {
			CurrencyConverter cc = new CurrencyConverter(); 
	 
	        System.out.print("Enter amount in INR: "); 
	        double inr = sc.nextDouble(); 
	 
	        System.out.println("\n--- Converted Amounts ---"); 
	        System.out.println("USD: " + cc.inrToUsd(inr)); 
	        System.out.println("EUR: " + cc.inrToEur(inr)); 
	        System.out.println("GBP: " + cc.inrToGbp(inr));
		  }
	}

}
