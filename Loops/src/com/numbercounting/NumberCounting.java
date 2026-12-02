package com.numbercounting;

public class NumberCounting {
	
	  public static void main(String[] args) {

	        int num = 1122335508;
	        int[] count = new int[10];

	        while (num > 0) {

	            int rem = num % 10;

	            count[rem]++;

	            num = num / 10;
	        }

	        for (int i = 0; i < 10; i++) {

	            if (count[i] > 0) {
	                System.out.println(i + " occurs " + count[i] + " times");
	            }
	        }
	    }
}
