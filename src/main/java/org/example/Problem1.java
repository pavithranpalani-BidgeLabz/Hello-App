package org.example;
import java.util.*;

public class Problem1 {
  public static void  employeeWage(){
      Scanner sc=new Scanner(System.in);
      Random rand=new Random();


      System.out.println("Welcome to Employee Wage Computation ");


     int present= rand.nextInt(0,2);

     if(present==0){
         System.out.println("Employee is Absent");
     }else{
          System.out.println("Employee is Present");
      }

    int wagePerHr=20;
     int fulldayTiming=8;
     int partTimeTiming=8;
     int workingdayPerMon=20;

     int monthlyWorkingHoursFullday=fulldayTiming*workingdayPerMon;
      int monthlyWorkingHoursParktime=partTimeTiming*workingdayPerMon;

      int totalWagesFullytime= monthlyWorkingHoursFullday*wagePerHr;
      int totalWagesParktime= monthlyWorkingHoursParktime*wagePerHr;

      System.out.println("Enter employee type f for fulltime or  p for part time");
      String employeeType=sc.next();

      switch(employeeType){
          case "f":
              System.out.println(totalWagesFullytime);
              break;
          default:
              System.out.println(totalWagesParktime);
      }
    }
}
