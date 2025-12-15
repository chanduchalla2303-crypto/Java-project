package com.chandu;

public class UserDefinedExceptionsImplementation extends Exception
{
	private static final long serialVersionUID = 1L;
	UserDefinedExceptionsImplementation()
	{
		
	}
	UserDefinedExceptionsImplementation(String ex)
	{
		super(ex);
	}

	public static void main(String[] args) 
	{
		String name[]= {"anu","balu","ramu","sita","ramya"};
		int accno[]= {1245,4567,2568,5689,8975};
		int balance[]= {100000,200000,78000,5000,89000};
		try
		{
				for(int i=0;i<5;i++)
				{
					System.out.println(name[i]+"\t"+accno[i]+"\t"+balance[i]);
					if(balance[i]<=10000)
					{
						UserDefinedExceptionsImplementation obj=new UserDefinedExceptionsImplementation("balance amount is less than minimum amount balance so your account number will be suspended");
						throw obj;	

					}
				}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("user defined exception implemented successfully");
		}
		
	}


	}