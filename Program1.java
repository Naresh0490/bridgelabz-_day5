package com.bridge;

import java.util.Random;
import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter number of times to flip coin");
		int N=scanner.nextInt();
		if(N<=0)
		{
			System.out.println("Enter a positive intger");
			return;
		}
		int head=0;
		int tail=0;
		Random random = new Random();
		for(int i=1;i<=N;i++)
		{
			double value = random.nextDouble();
			if(value<0.5)
			{
				head++;
			}
			else
			{
				tail++;
			}
		}
		double headPercentage=(head*100.0)/N;
		double tailsPercentage=(tail*100.0)/N;
		System.out.println("Heads Percentage "+headPercentage);
		System.out.println("Tails Percentage "+tailsPercentage);
	}

}
