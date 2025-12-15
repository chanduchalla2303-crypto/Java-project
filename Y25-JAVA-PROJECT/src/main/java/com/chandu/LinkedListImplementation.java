package com.chandu;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListImplementation 
{

	public static void main(String[] args) 
	{
		LinkedList<String> fr=new LinkedList<String>();
		fr.add("banana");
		fr.add("apple");
		fr.add(null);
		fr.add("orange");
		fr.add("grapes");
		fr.add("mango");
		System.out.println("first names are :");
		//forward
		Iterator<String> i1=fr.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		//backward direction
	
	
	}

}
