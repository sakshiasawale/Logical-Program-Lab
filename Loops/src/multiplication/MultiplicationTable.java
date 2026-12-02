package multiplication;

public class MultiplicationTable {

//	Print the multiplication table of any number (e.g. 5). 
	int i;
	public void table()
	{
		for (i =1;i<=50;i++)
		{
			if (i%5==0)
			{
				System.out.println(i);
			}
		}
	}
	
	public static void main(String[] args) {
		MultiplicationTable m = new MultiplicationTable();
		m.table();
	}
}
