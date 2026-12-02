package com.factorial;

//Find the factorial of a number. 
public class Factorial {

	int i;
	int fact =1; 
	public void fact()
	{
		for(i=1;i<=10;i++)
		{
			fact = fact *i;
			
		}
		System.out.println(fact);
	}
	public static void main(String[] args) {
		Factorial f = new Factorial();
		f.fact();
	}
	
}
