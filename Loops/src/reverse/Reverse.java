package reverse;

//Write a Java program to print numbers from 50 to 1 in reverse order. 

public class Reverse {

	public void m1()
	{
		for(int i=50;i>=1;i--)
		{
			System.out.println(i);
		}
	}
	
	public static void main(String[] args) {
		Reverse r = new Reverse();
		r.m1();
	}
	
}
