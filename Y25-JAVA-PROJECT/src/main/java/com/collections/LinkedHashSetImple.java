package com.collections;

import java.util.LinkedHashSet;

public class LinkedHashSetImple {
	public static void main(String[] args) 
	{
		LinkedHashSet<String> lh=new LinkedHashSet<String>();
		System.out.println("Actors Names are:");
		lh.add("Allu Arjun");
		lh.add(null);
		lh.add("Iliyana");
		lh.add("minakshi");
		lh.add("Samantha");
		lh.add("Balayya");
		lh.add("Prabhas");
		lh.remove("Balayya");
		for(String s:lh)
		{
			System.out.println(s);
		}
		System.out.println(lh.contains("Balayya"));
		System.out.println("Size of Object:y "+lh.size());

	}


}
