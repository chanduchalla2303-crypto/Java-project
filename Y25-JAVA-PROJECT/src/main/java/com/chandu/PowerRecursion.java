//Find power of x using recursion 
package com.chandu;

import java.util.Scanner;

public class PowerRecursion {

    static long power(int x, int n) {
        if (n == 0)
            return 1;
        return x * power(x, n - 1);
    }

	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (x): ");
        int x = sc.nextInt();

        System.out.print("Enter exponent (n): ");
        int n = sc.nextInt();

        System.out.println(x + "^" + n + " = " + power(x, n));
        sc.close();
 
	}

}
