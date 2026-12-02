package odd;

//Write a Java program to calculate the sum of odd numbers from 1 to 20. 

public class Odd {

	int i;
	int sum;
	
	public void m1()
	{
		for(i=1;i<=20;i++)
		{
			if(i%2==1)
			{
				
				sum = sum+i;
				System.out.println(sum);
			}
		}
	}
	public static void main(String[] args) {
		Odd o = new Odd();
		o.m1();
	}
	
}
