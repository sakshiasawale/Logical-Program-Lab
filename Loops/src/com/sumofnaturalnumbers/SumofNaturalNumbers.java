package com.sumofnaturalnumbers;

//Find the sum of the first 100 natural numbers
public class SumofNaturalNumbers {

	int i;
	int sum = 0;
	
	public void m1()
	{
		for(i =1;i<=100;i++)
		{
			sum = sum+i;
		}
		System.out.println("Addition is:"+sum);
	}
	
	public static void main(String[] args) {
		SumofNaturalNumbers s = new SumofNaturalNumbers();
		s.m1();
		
	}
}
