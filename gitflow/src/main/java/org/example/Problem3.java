package org.example;

import java.util.Scanner;

public class Problem3 {
    void sum(){

        Scanner sc = new Scanner(System.in);

        System.out.println("problem3:sum of n natural numbers");
        System.out.println("Enter a natural number");
        int input =sc.nextInt();

        int sum = 0;
        int i = 1;

        while (i <= input) {
            sum = sum + i;
            i++;
        }
        System.out.println("Sum of first " + input + " natural numbers is: " + sum);

    }
}
