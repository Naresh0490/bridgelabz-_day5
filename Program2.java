package com.bridge;

import java.util.Scanner;

public class Program2 {

	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a year");
		int year=scanner.nextInt();
		leapYear(year);
		
	}
	public static void leapYear(int year)
	{
		if((year%4==0) || (year%400==0) && (year%100!=0))
		{
			System.out.println("Leap-Year");
		}
		else
		{
			System.out.println("Not Leap Year");
		}
	}

}
