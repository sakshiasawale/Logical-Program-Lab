package com.prime;

public class Prime {

	public static void main(String[] args) {
		
		int num = 2;
		boolean isPrime = false;
		
		if(num <=1)
		{
			System.out.println("Num is not Prime");
		}
//		else if(num == 2)
//		{
//			System.out.println("Number is prime");
//		}
		else
		{
			for(int i = 2;i<num;i++)
			{
				if(num %i==0)
				{
					isPrime = true;
				
				}
			}
			
			if(isPrime)
			{
				System.out.println("Number is not Prime");
			}
			else
			{
				System.out.println("Number is prime");
			}
		}
	}
	
	
	
}
