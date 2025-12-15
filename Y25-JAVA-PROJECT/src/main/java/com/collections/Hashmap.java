package com.collections;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, Integer>hm=new HashMap<Integer, Integer>();
		hm.put(1, 50);
		hm.put(2, 500);
		hm.put(8, 505);
		hm.put(9, 600);
		hm.put(7, 506);
		hm.put(4, 50);//repersents on BASED on key//hash map will represent dat IN SET format 
		System.out.println("map elements are"+hm);
	System.out.println("get kaysfrom map object"+hm.keySet());//to retrive key7s from map object we use key set method //list format
	
	System.out.println("get values from map object"+hm.values());//to retrive on;ly values from map object we use values//list order
	//Retrieve elements from map object 
	for(Map.Entry<Integer, Integer>m:hm.entrySet()) 
	{
		System.out.println(m.getKey());
	}


}

	}