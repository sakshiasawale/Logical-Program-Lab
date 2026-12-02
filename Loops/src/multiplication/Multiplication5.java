package multiplication;

  
//Write a Java program to print the multiplication table of 5. 
public class Multiplication5 {

	int i;
	
	public void m1()
	{
		for(i = 1;i<=50;i++)
		{
			
			if(i%5==0)
			{
				System.out.println("5 * " + i + " = " + (5 * i));
			}
		}
	}
	
	public static void main(String[] args) {
		Multiplication5 m = new Multiplication5();
		m.m1();
	}
}
