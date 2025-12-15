package com.chandu;

public class ArraysDemo {

	public static void main(String[] args)
	{
		int a[] = {10,20,30,40,50};
		/*System.out.println("Array Elements are:");
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		System.out.println(a[3]);
		System.out.println(a[4]);
		System.out.println("Array Elements are with loops:");
		for(int i=0;i<a.length;i++)
		{
			if(i==3)
			{
			 //System.exit(1);
			 //break;
			}
		System.out.println(a[i]);
		}
		//array creation new operator
		int[] b=new int[] {100,200,300,400,500};
		//access array elements using loop
		for(int i=0;i<b.length;i++)
		{
			System.out.println(b[i]);
		}
		//another way for creating array using new operator
		int c[]=new int[5];
		c[0]=5;
		c[1]=15;
		System.out.println("array elements with default value:");
		for(int i=0;i<c.length;i++)
		{
			System.out.println(c[i]);
		}*/
	//accessing of array elements using for each loop
		System.out.println("accessing of array elements using for each loop");
		for(int x:a)
		{
		 System.out.println(x);
		}
	System.out.println("end of loop");
	}
}
