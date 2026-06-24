package com.bridge;

import java.util.Scanner;

public class Program5 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		primeFactors(N);
	}
	public static void primeFactors(int n)
	{
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				if(checkPrime(i))
				{
					System.out.print(i+" ");
				}
			}
		}
	}
	public static boolean checkPrime(int n)
	{
		if(n<2)
		{
			return false;
		}
		for(int i=2;i<=n/2;i++)
		{
			if(n%i==0)
			{
				return false;
			}
		}
		return true;
			
			
	}

}
