package week1;

import java.util.Scanner;

public class qns8 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter the first integer: ");
		int num1 = scanner.nextInt();
		
		System.out.print("Enter the second integer: ");
		int num2 = scanner.nextInt();
		
		int sum = num1 + num2;
		int difference = num1 - num2;
		int product = num1 * num2;
		
		System.out.println("Addition: " + sum);
		System.out.println("Subtraction: " + difference);
		System.out.println("Multiplication: " + product);
		
		if (num2 != 0) {
			double quotient = (double) num1 / num2;
			System.out.println("Division: " + quotient);
		} else {
			System.out.println("Division: Cannot divide by zero.");
		}
		
		scanner.close();
	}

}