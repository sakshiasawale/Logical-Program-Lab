package com.patternprinting;

public class Char {

	public static void main(String[] args) {
//		for(char ch = 'A' ; ch <= 'D';ch++)
//		{
//			System.out.print(ch+" ");
//		}
//		System.out.println();

//		for(char i = 'A'; i <= 'D';i ++)
//		{
//			for(int j = 1;j <= 4;j++)
//			{
//				System.out.print(i);
//			}
//			System.out.println();
//		}

//		for (int i = 1; i <= 4; i++) {
//			for (char ch = 'A'; ch <= 'D'; ch++) {
//				System.out.print(ch + " ");
//			}
//			System.out.println();
//		}

//
//		for(char i = 0 ; i < 4 ;i ++)
//		{
//			for(char j ='A' ;j <= 'A' + i;j++)
//			{
//				System.out.print(j);
//			}
//			System.out.println();
//		}

		for (int i = 1; i <= 7; i++) {

			char ch;

			if (i % 2 != 0) {
				ch = (char) ('A' + (i / 2));
				System.out.print(ch + " " + ch + " " + ch);
			} else {
				int num = i / 2 + 1;
				System.out.print(num + " " + num + " " + num);
			}

			System.out.println();

		}

	}

}
