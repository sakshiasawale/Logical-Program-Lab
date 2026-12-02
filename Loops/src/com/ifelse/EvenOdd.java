package com.ifelse;

public class EvenOdd {

	public void dispalyEvenOdd()
	{
		for(int i=2;i<=50;i++) 
		{
			if(i %2 ==0)
			{
				System.out.println("Even Number:"+" "+i);
				
			}
		}
	}
	
	public static void main(String[] args) {
		
		EvenOdd e = new EvenOdd();
        e.dispalyEvenOdd();
		
	}
}
