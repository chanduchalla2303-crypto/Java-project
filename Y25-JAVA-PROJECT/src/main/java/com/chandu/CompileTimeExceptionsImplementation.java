package com.chandu;

import java.io.DataInputStream;
import java.io.IOException;

public class CompileTimeExceptionsImplementation {
	@SuppressWarnings("deprecation")
	public static void main(String[] args)throws IOException
	{
		DataInputStream dis=new DataInputStream(System.in);
		System.out.println("Enter u r name:");
		String s2=dis.readLine();
		System.out.println("Enter name is="+s2);
		

	}

}
