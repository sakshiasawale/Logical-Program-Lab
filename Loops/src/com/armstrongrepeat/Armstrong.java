package com.armstrongrepeat;

public class Armstrong {

	public static void main(String[] args) {

		int num = 153 ;
		int count = 0;
		int sum = 0;
		int temp = num;
		
		
		while (temp > 0) {
			count++;
			temp = temp / 10;
		}

		temp = num;
		System.out.println("Count: " + count);

		while (temp > 0) {
			int rem = temp % 10; // 9243
			int power = 1;
			for (int i = 1; i <= count; i++) {
				power = power * rem;
			}
			sum += power;
			temp = temp / 10;

		}

		if (sum == num) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("Not Armstrong number");
		}

	}
}
