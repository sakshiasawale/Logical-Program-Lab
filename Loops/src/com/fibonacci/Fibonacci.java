package com.fibonacci;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 1;
		int c;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Number of term:");
		int temp = sc.nextInt();
		
		for(int i = 1; i <=temp;i++)
		{
			System.out.println(a);
			c = a + b;
			a = b;
			b = c;
			
		}
	}
}
