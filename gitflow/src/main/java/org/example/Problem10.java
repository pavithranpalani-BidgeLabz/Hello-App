package org.example;

import java.util.Scanner;

public class Problem10 {

//    Enter two numbers and do the following arithmetic Operations find max and min.
//    i) a+b*c ii) c+a/b
//    iii) a%b+c iV) a*b+c


    void maxmin(){

        Scanner sc= new Scanner(System.in);

        System.out.println("problem8:  arithmetic Operations find max and min");

        System.out.println("Enter value for a");
        int a= sc.nextInt();

        System.out.println("Enter value for b");
        int b= sc.nextInt();

        System.out.println("Enter value for c");
        int c= sc.nextInt();

        int operation1=a+b*c;
        int operation2=c+a/b;
        int operation3=a%b+c;
        int operation4=a*b+c;

        int max = operation1;
        int min = operation1;

        System.out.println("operation1:"+operation1+" "+"operation2:"+operation2+" "+"operation3:"+operation3+" "+"operation4:"+operation4);

        if (operation2 > max) max = operation2;
        if (operation3 > max) max = operation3;
        if (operation4 > max) max = operation4;

        if (operation2 < min) min = operation2;
        if (operation3 < min) min = operation3;
        if (operation4 < min) min = operation4;

        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}
