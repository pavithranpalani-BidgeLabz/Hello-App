package org.example;
import java.util.Scanner;

public class Problem8 {

    void vowel(){
        Scanner sc = new Scanner(System.in);

        System.out.println("problem8:  Program to Check Vowel or Consonant");
        System.out.println("Enter a character: ");

        char input= sc.next().toLowerCase().charAt(0);

        switch (input){
            case 'a':
                System.out.println("enter charater is vowel");
                break;
            case 'e':
                System.out.println("enter charater is vowel");
                break;
            case 'i':
                System.out.println("enter charater is vowel");
                break;
            case 'o':
                System.out.println("enter charater is vowel");
                break;
            case 'u':
                System.out.println("enter charater is vowel");
                break;
            default:
                System.out.println("Eneter charater is Consonant");


        }

    }
}
