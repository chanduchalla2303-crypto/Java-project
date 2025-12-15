//Electricity Bill Calculator (OOP version)
package com.chandu;
import java.util.Scanner; 

//Class for Electricity Bill 
class Bill { 
 int units; 


 // Method to set units 
 void setUnits(int u) { 
     units = u; 
 } 

 // Method to calculate bill 
 double getBill() { 
     double bill; 

     if (units <= 100) { 
         bill = units * 5; 
     } else if (units <= 200) { 
         bill = 100 * 5 + (units - 100) * 7; 
     } else { 
         bill = 100 * 5 + 100 * 7 + (units - 200) * 10; 
     } 

     return bill; 
 } 
} 

//Main class

public class ElectricityBillOOP {

	public static void main(String[] args) 
	{
		   try (Scanner sc = new Scanner(System.in)) {
			Bill b = new Bill(); // object created 
	 
	        System.out.print("Enter units consumed: "); 
	        int units = sc.nextInt(); 
	 
	        b.setUnits(units);  // store in object 
	 
	        double amount = b.getBill(); // call method 
	 
	        System.out.println("Total Electricity Bill: Rs " + amount);
		   } 
	}

}
