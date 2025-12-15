package com.chandu;
import java.util.Vector;

public class VectorImplementation 
{

	public static void main(String[] args) 
	{
       Vector<String> v1=new Vector<String>();
       v1.add("Ramu");
       v1.add("anu");
       v1.add(null);
       v1.add(2,"mahi");
       v1.add(null);
       v1.add(1,"raju");
        System.out.println("objects elements are:"+v1);
       v1.set(2,"balaya");
       System.out.println("objects elements are:"+v1);
       v1.remove(2);
       System.out.println("object elements are:"+v1);
	}
}
   