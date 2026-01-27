package org.example;
import java.util.*;
public class Problem2 {

    void alg(){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter points1 of line one ");
        double x1=sc.nextDouble();
        double y1=sc.nextDouble();

        System.out.println("Enter points2 of line  one");
        double x2=sc.nextDouble();
        double y2=sc.nextDouble();

        Double line1Length=Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));


        System.out.println("Enter points1 of line two ");
        double x3=sc.nextDouble();
        double y3=sc.nextDouble();

        System.out.println("Enter points2 of line  two");
        double x4=sc.nextDouble();
        double y4=sc.nextDouble();

        Double line2Length=Math.sqrt(Math.pow(x4 - x3, 2) + Math.pow(y4 - y3, 2));

        System.out.println("Line 1 Length: " + line1Length);
        System.out.println("Line 2 Length: " + line2Length);


        if ((line1Length).equals(line2Length)) {
            System.out.println("Both lines are equal");
        } else {
            System.out.println("Lines are not equal");
        }


        int comparisonResult = line1Length.compareTo(line2Length);

        if (comparisonResult == 0) {
            System.out.println("Both lines are equal");
        } else if (comparisonResult > 0) {
            System.out.println("Line 1 is greater than Line 2");
        } else {
            System.out.println("Line 1 is smaller than Line 2");
        }


    }

}
