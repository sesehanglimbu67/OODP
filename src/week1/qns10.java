package week1;

import java.util.Scanner;

public class qns10 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter the quantity of items: ");
		int quantity = scanner.nextInt();
		
		System.out.print("Enter the price per item: ");
		double price = scanner.nextDouble();
		
		double totalCost = quantity * price;
		
		System.out.println("Total cost: " + totalCost);
		
		scanner.close();
	}

}