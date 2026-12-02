package taxlab;

import java.util.Scanner;

public class TaxLab {
	
	public void m1()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Salary:");
		double salary = sc.nextDouble();
		
		if(salary <= 400000 && salary > 0)
		{
			System.out.println("No Tax");
		}
		else if (salary > 400000 && salary <= 800000)
		{
			double tax = (salary -400000)/100*5;
			System.out.println(tax);
		}
		else if(salary <= 1200000 && salary > 800000)
		{
			double tax =(salary -800000)/100*10+20000;
			System.out.println(tax);
		}
		else if(salary > 1200000 && salary <= 1600000)
		{
			double tax = (salary - 1200000)/100*15+60000;
			System.out.println(tax);
		}
		else if(salary > 1600000 && salary <=200000)
		{
			double tax = (salary - 1600000)/100*20+120000;
			System.out.println(tax);
		}
		else if(salary > 2200000 && salary <= 2600000)
		{
			double tax = (salary - 2200000)/100*25+200000;
			System.out.println(tax);
		}
		else if(salary > 300000)
		{
			double tax = (salary - 2600000)/100*30+250000;
			System.out.println(tax);
		}
	}
	public static void main(String[] args) {
		TaxLab t = new TaxLab();
		t.m1();
	}

}
