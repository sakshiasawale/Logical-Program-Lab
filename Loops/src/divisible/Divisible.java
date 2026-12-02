package divisible;
//Print all numbers from 1 to 100 divisible by both 3 and 5. 
public class Divisible {

	int i;
	
	public void m1()
	{
		for(i =1;i<=100;i++)
		{
			if (i %3==0 && i % 5==0)
			{
				System.out.println("Divisible by 3 & 5 is :"+i);
			}
		}
	}
	
	public static void main(String[] args) {
		Divisible d = new Divisible();
		d.m1();
	}
}
