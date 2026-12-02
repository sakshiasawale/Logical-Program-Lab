package com.armstrong;

public class ArmStrong {

	public static void main(String[] args) {
		
		int num = 153;
		int rem;
		int sum = 0;
		int temp = num;
		
		while(num >0)
		{
			rem = num % 10;
			sum = sum + rem * rem * rem;
			num = num /10;
		}
		if(sum == temp)
		{
			System.out.println("Number is Armstrong");
		}
		else
		{
			System.out.println("Number is not Armstrong");
		}
	}
	
}
