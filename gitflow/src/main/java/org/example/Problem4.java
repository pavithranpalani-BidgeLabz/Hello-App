package org.example;

import java.util.Scanner;

public class Problem4 {

    void reverseFunction(){
        Scanner sc= new Scanner(System.in);

        System.out.println("problem3: reverse the integer number");
        System.out.println("Enter a integer number");
        int input =sc.nextInt();

        int reverse = 0;

        while (input != 0) {
            int digit = input % 10;
            reverse = reverse * 10 + digit;
            input = input    / 10;
        }

        System.out.println("Reversed number is: " + reverse);
    }
}
