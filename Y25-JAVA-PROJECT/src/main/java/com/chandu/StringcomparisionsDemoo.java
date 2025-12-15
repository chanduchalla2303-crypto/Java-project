package com.chandu;

public class StringcomparisionsDemoo {
	public static void main(String[] args) 
	{
		String s1="hello";
		//String s2="hello";
		/*In this application of java the two strings s1 and s2 has different operators called (new) operator in s2 and assignment operator(=) in s1
		so thats the reason the two strings are not equal*/
		String s2=new String("hello");
		if(s1==s2)
		{
			System.out.println("Two Strings are equal");
		}
		else
		{
			System.out.println("Two Strings are not equal");
		}

	}
}
