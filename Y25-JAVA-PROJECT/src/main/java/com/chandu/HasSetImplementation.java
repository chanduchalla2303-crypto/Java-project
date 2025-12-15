package com.chandu;

import java.util.HashSet;
import java.util.Iterator;

public class HasSetImplementation {
	public static void main(String[] args) 
	{
		HashSet<Integer> h1=new HashSet<Integer>();
		h1.add(10);
		h1.add(20);
		h1.add(30);
		h1.add(200);
		h1.add(300);
		h1.add(10);
		h1.add(null);
		System.out.println("Collection Elements are:"+h1);
		System.out.println("collection object is Empty:"+h1.isEmpty());
		System.out.println("collection element is avaliable or not:"+h1.contains(20));
		System.out.println("collection element is avaliable or not:"+h1.contains(200));
		h1.remove(20);
		//traversing by iterator
		Iterator<Integer> i1=h1.iterator(); 
			/*for(int i:h1)
			{
				System.out.println(i);
			
	
			}*/
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		System.out.println("Size of object:"+h1.size());
		System.out.println("An Address of Object:"+h1.hashCode());
	}


}
