package com.chandu;
class Demo2
{ 
	int a=10;
	static int b=10;
	
}

public class StaticVariableandinstanceVariableDemo 
{

	public static void main(String[] args) 
	{
		Demo2 d1=new Demo2();
		Demo2 d2=new Demo2();
		Demo2.b++;
		System.out.println(d1.a);
		System.out.println(d2.a);
		Demo2.b++;
		System.out.println(Demo2.b);
		System.out.println(Demo2.b);
	}

}

