package com.bridge;

import java.util.Scanner;

public class Program3 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int base=scanner.nextInt();
		int exp=scanner.nextInt();
		long res = power(base,exp);
		System.out.println(res);
	}
	public static long power(int base,int exp)
	{
		if(exp==0)
		{
			return 1;
		}
		return base*power(base,exp-1);
		
	}

}
