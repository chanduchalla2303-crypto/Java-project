package com.chandu;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Teacher2 implements Serializable
{
	private static final long serialVersionUID = 1L;
	int tid;
	String tname;
	double tsal;
	public Teacher2(int tid, String tname, double tsal) 
	{
		super();
		this.tid = tid;
		this.tname = tname;
		this.tsal = tsal;
	}
	void display()
	{
		System.out.println(this.tid +"\t"+this.tname +"\t"+this.tsal);
	}
	
}
public class ObjectSerializationImplementation {
	public static void main(String[] args) 
	{
		Teacher2 anu=new Teacher2(1234,"Anushka", 1000000.56);
		try
		{
		//Object Serialization 
		FileOutputStream fos=new FileOutputStream("minu.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos); 
		oos.writeObject(anu);
		fos.close();
		oos.close();
		}
		catch (Exception e) 
		{ 	
			System.out.println(e);
			
		}
		finally 
		{
			System.out.println("Object stored into file");
		}
		//Object DeSerialization
		System.out.println("Read an object from File");
		try
		{
			FileInputStream fis=new FileInputStream("minu.txt");
			ObjectInputStream ois=new ObjectInputStream(fis);
			Teacher2 bala=(Teacher2)ois.readObject();
			bala.display();
			fis.close();
			ois.close();
		}
		catch (Exception e) 
		{
			System.out.println(e);
		}
		finally 
		{
			System.out.println("De Serialization done Successfully:");
		}
	}

}
