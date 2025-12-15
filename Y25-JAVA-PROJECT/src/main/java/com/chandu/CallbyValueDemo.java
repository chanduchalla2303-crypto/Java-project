package com.chandu;

import java.util.Scanner;

class samplecall
{
	void swap(int num1,int num2)
	{
		int temp;
		temp=num1;
		num1=num2;
		num2=temp;
		
	}
}

public class CallbyValueDemo 
{

	public static void main(String[] args) 
	{
      int num1,num2;
      try (Scanner s1 = new Scanner(System.in)) {
		System.out.println("Enter first number:");
		  num1=s1.nextInt();
		  System.out.println("Enter second number:");
		  num2=s1.nextInt();
	}
      System.out.println("before swap:");
      System.out.println("num1="+num1+"\t"+"num=2"+num2);
      samplecall sc=new samplecall();
      sc.swap(num1, num2);
      System.out.println("after swap: ");
      System.out.println("num1="+num1+"\t"+"num2="+num2);
      
		
	}

}
