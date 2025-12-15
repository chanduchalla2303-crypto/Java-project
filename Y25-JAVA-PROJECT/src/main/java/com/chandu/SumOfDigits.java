//Sum of Digits of a Number (Using while Loop)
package com.chandu;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0;
        int original = num;

        while (num != 0) {
            int digit = num % 10;   // extract last digit
            sum += digit;           // add digit to sum
            num /= 10;              // remove last digit
        }

        System.out.println("Sum of digits of " + original + " = " + sum);

        sc.close();

	}

}
