package squaresum;


//Write a Java program to calculate the sum of squares of numbers from 1 to 10. 
public class SquareSum {

	int i;
	int sum;
	
	public void m1()
	{
		for(int i =1;i<=10;i++)
		{
			sum = sum+(i*i);
		}
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		SquareSum s = new SquareSum();
		s.m1();
	}
}
