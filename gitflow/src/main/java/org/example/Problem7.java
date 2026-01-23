package org.example;

import java.util.Scanner;

public class Problem7 {
    void palindrom(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        for (; n > 0; n = n / 10) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
        }

        if (original == reverse) {
            System.out.println("Palindrome number");
        } else {
            System.out.println("Not a palindrome number");
        }
    }
}
