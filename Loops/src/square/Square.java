package square;

//Write a Java program to print the squares of numbers from 1 to 10.
public class Square {

	int i;
	int s;

	public void m1() {
		for (int i = 1; i <= 10; i++) {
			s = i * i;
			System.out.println(s);
		}

	}

	public static void main(String[] args) {
		Square s = new Square();
		s.m1();
	}
}
