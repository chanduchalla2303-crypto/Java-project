package com.chandu;

import java.util.Scanner;

public class ControlStatementsDemo {

	public static void main(String[] args) 
	{
		int a,b;
		String name;
		try (Scanner s1 = new Scanner(System.in)) {
			System.out.println("enter your name");
			name=s1.nextLine();
			System.out.println("enter a value:");
			a=s1.nextInt();
			System.out.println("enter b value:");
			b=s1.nextInt();
		}
		System.out.println("a value="+a);
		System.out.println("b value="+b);
		System.out.println("name="+name);
		if(a>b)
		{
			System.out.println("a is bigger");
		}
		else
		{
			System.out.println("b is bigger");
		}
		if(a>0)
			System.out.println("a is positive");
		else if(a<0)
			System.out.println("a is negative");
		else
			System.out.println("a is zero");
		if(a==1)
			System.out.println("monday");
		else if(a==2)
			System.out.println("tuesday");
		else if(a==3)
			System.out.println("wednesday");
		else if(a==4)
			System.out.println("thursday");
		else if(a==5)
			System.out.println("friday");
		else if(a==6)
			System.out.println("saturday");
		else if(a==7)
			System.out.println("sunday");
		else
			System.out.println("invalid day");	
	   }
}