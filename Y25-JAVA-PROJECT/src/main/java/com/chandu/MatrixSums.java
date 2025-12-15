//Matrix Boundary sum and diagonal sum combined 
package com.chandu;

import java.util.Scanner;

public class MatrixSums {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size (n × n): ");
        int n = sc.nextInt();

        int a[][] = new int[n][n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = sc.nextInt();

        int boundarySum = 0;
        int diagonalSum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                // Boundary Element
                if (i == 0 || j == 0 || i == n - 1 || j == n - 1)
                    boundarySum += a[i][j];

                // Diagonals
                if (i == j)
                    diagonalSum += a[i][j];
                if (i + j == n - 1)
                    diagonalSum += a[i][j];
            }
        }

        System.out.println("Boundary Sum = " + boundarySum);
        System.out.println("Diagonal Sum (including both diagonals) = " + diagonalSum);

        sc.close();

	}

}
