package com.bridge;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int dividend=scanner.nextInt();
		int divisor=scanner.nextInt();
		int quotient=dividend/divisor;
		int remainder=dividend%divisor;
		System.out.println("Quotient: "+quotient);
		System.out.println("Divisor: "+divisor);
	}

}
