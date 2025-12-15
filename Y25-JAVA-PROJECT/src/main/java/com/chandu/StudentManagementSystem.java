// Menu-Driven Student Management System — Create, display, and update student records
package com.chandu;
import java.util.Scanner; 

class Student { 
    int roll; 
    String name; 
    int marks; 
}

public class StudentManagementSystem 
{

	public static void main(String[] args) 
	{
		 try (Scanner sc = new Scanner(System.in)) {
			Student s = new Student();   // only one student for simple demo 
	        int choice; 
	        do { 
	            System.out.println("\n--- Student Management Menu ---"); 
	            System.out.println("1. Create Student Record"); 
	            System.out.println("2. Display Student Record"); 
	            System.out.println("3. Update Student Marks"); 
	            System.out.println("4. Exit"); 
	            System.out.print("Enter your choice: "); 
	            choice = sc.nextInt(); 
	            switch (choice) { 
	                case 1: 
	                    System.out.print("Enter Roll Number: "); 
	                    s.roll = sc.nextInt(); 
	                    sc.nextLine(); // clear buffer 
	                    
	                    System.out.print("Enter Name: "); 
	                    s.name = sc.nextLine();    
	                    System.out.print("Enter Marks: "); 
	                    s.marks = sc.nextInt(); 
	                    System.out.println("Student record created!"); 
	                    break; 
	 
	                case 2: 
	                    System.out.println("\n--- Student Details ---"); 
	                    System.out.println("Roll No: " + s.roll); 
	                    System.out.println("Name    : " + s.name); 
	                    System.out.println("Marks   : " + s.marks); 
	                    break; 
	 
	                case 3: 
	                    System.out.print("Enter new marks: "); 
	                    s.marks = sc.nextInt(); 
	                    System.out.println("Marks updated!"); 
	                    break; 
	 
	                case 4: 
	                    System.out.println("Exiting..."); 
	                    break; 
	 
	                default: 
	                    System.out.println("Invalid choice!"); 
	            } 
	 
	        } while (choice != 4);
		 }
		
	}

}
