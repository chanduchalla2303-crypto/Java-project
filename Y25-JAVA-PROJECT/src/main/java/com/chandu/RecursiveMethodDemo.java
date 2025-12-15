package com.chandu;

import java.util.Scanner;

public class RecursiveMethodDemo 
{
   static int factorial(int n)
    {
	   if(n==0)
		   return 1;
	   else
		   
    return n*factorial(n-1);
    	
    }
	public static void main(String[] args) 
	{
       try (Scanner s1 = new Scanner(System.in)) {
		System.out.println("Enter no to which we want to find factorial");
		   int  n=s1.nextInt();
		   int result=factorial(n);
		   System.out.println("factorial of"+n+":"+ result);
	   }
		
	}

}
