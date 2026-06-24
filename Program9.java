package com.bridge;

import java.util.Scanner;

public class Program9 {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		char ch=scanner.next().charAt(0);
		checkVowelConsonant(ch);
	}
	public static void checkVowelConsonant(char ch)
	{
		if(ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U' || ch=='a' || 
				ch=='e' || ch=='i' || ch=='o' || ch=='u')
		{
			System.out.println("Vowel");
		}
		else
		{
			System.out.println("Consonant");
		}
			
	}

}
