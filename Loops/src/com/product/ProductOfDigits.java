package com.product;

public class ProductOfDigits {
    public static void main(String[] args) {

        int num = 2913;
        int product = 1;

        while (num > 0) {
            int digit = num % 10;
            product = product * digit;
            num = num / 10;
        }

        System.out.println("Product of digits = " + product);
    }
}
