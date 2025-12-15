package com.chandu;
class sample
{
   int a=10;
   String name="Balu";
   void display()
	
{
	   System.out.println("a value="+a);
	   System.out.println("Name="+name);
	   
	   
}	   
}
public class NewDemo
{

	public static void main(String[] args) 
	{
		sample s1=new sample();
		s1.display();
		System.out.println(s1 instanceof sample);
		
	}

}
