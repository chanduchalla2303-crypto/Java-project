package com.collections;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListImplementation {
	public static void main(String[] args) throws Exception
	{
		ArrayList<Double> a1=new ArrayList<Double>();
		System.out.println("Employee Salaries are:");
		a1.add(10.56);
		//a1.addLast(10.89);
		a1.add(10.56);
		a1.add(100.56);
		a1.add(200.56);
		a1.add(105.56);
		a1.add(3,20.56);
		a1.add(null);
		System.out.println(a1.contains(10.56));
		System.out.println("Object Elements are:");
		Iterator<Double> d1=a1.iterator();
		while (d1.hasNext()) 
		{
			System.out.println(d1.next());
			
		}
			System.out.println("Element avaliable at:"+"\t"+a1.indexOf(10.56));
			System.out.println("Element avaliable at:"+"\t"+a1.lastIndexOf(10.56));
			System.out.println("Size of an Object:"+a1.size());
			a1.set(3,7.89);
			System.out.println("get Element at:"+a1.get(2));
			System.out.println("get object elements:"+a1.get(3));
			a1.remove(2);
			System.out.println("Object Elements After Remove Operation are:");
			Iterator<Double> d2=a1.iterator();
			while (d2.hasNext()) 
			{
				System.out.println(d2.next());
				
			}
		}
}
