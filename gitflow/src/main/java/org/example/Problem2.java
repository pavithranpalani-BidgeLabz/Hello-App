package org.example;

import java.util.Scanner;

public class Problem2 {

    void displayUnits(){

        Scanner sc = new Scanner(System.in);

        System.out.println("problem2: Read a Number 1,10,100,1000 and display unit, ten hundred");
        System.out.println("Enter among these number 1,10,100,1000");
        int input =sc.nextInt();


        if(input==1) {
            System.out.println("unit");
        }else if (input==10) {
            System.out.println("tens");
        }else if (input==100) {
            System.out.println("hundred");
        }else if (input==1000) {
            System.out.println("thousands");
        }else{
            System.out.println("Enter input is not a valid enter among these number 1,10,100,1000");

        }
    }
}
