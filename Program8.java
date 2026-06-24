package com.bridge;

import java.util.Scanner;

public class Program8 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		checkEvenOdd(N);
	}
	public static void checkEvenOdd(int n)
	{
		if(n%2==0)
		{
			System.out.println("Even");
		}
		else
		{
			System.out.println("Odd");
		}
	}

}
