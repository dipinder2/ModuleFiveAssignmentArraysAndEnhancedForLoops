package com.dipinder.module;
//
//
//Write a Java program that does the following:
//Define two (2) input matrices and create an empty result matrix. 
//Use an enhanced for loop to find the multiplication of the two (2) matrices. 
//Display the resulting matrix after all calculations are complete. 
//Submit a link to your assignment repository below.


public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matrixA = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		int[][] matrixB = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};
		int[][] resultMatrix = new int[3][3];
		for (int i = 0; i < matrixA.length; i++) {
			for (int j = 0; j < matrixB[0].length; j++) {
				for (int k = 0; k < matrixA[0].length; k++) {
					resultMatrix[i][j] += matrixA[i][k] * matrixB[k][j];
				}
			}
		}
		System.out.println("Result of Matrix Multiplication:");
		for (int[] row : resultMatrix) {
			for (int value : row) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
		
	}

}
