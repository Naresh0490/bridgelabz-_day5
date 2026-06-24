package com.bridge;

import java.util.Scanner;

public class Program4 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		harmonicValue(N);
	}
	public static void harmonicValue(int n)
	{
		double sum=0.0;
		for(int i=1;i<=n;i++)
		{
			sum+=1.0/i;
		}
		System.out.println("Harmonic Value: "+sum);
	}

}
