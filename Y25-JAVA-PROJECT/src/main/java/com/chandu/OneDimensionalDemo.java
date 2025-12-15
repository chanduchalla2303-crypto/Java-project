package com.chandu;

import java.util.Scanner;

public class OneDimensionalDemo 
{

	public static void main(String[] args) 
	{
		int a[]= {10,20,30,40,50};
		int n;
		System.out.println("array elements;");
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		System.out.println(a[3]);
		System.out.println(a[4]);
		for(int i=0;i<a.length;i++)
		{
			/*if(i==3)
			{
				System.exit(0);;
			}
			System.out.println(a[i]);*/
		}
		//creating an array using new operator
		/*Dint[] b=new dint[] {101,201,301,401,501};
		for(dint i=0;i<b.length;i++)
		{
			System.out.println(b[i]);
		}
		//another way of creating an array using new operator
		dint c[]=new dint[5];//static memory 
		c[0]=1;
		c[1]=2;
		for(int i=0;i<c.length;i++)
		{
			System.out.println(c[i]);
		}*/
		//using for each loop
		for(int x:a)
		{
			System.out.println(x);
			
		}
		//read an array elements kb
		System.out.println("enter size of array");
		try (Scanner s1 = new Scanner(System.in)) {
			n=s1.nextInt();
			System.out.println("enter Array elements:");
			for (int i=0;i<n;i++)
			{
			System.out.println("enter" +"\t"+(i+1)+"\t" +"element:");
			a[i]=s1.nextInt();
			}
		}
		System.out.println("Array elements are:");
		for (int i=0;i<n;i++)
		{	
		System.out.println(a[i]);
		}
		
		System.out.println("end of loop");
		
	}

}	
		