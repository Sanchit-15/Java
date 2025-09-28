package com.sanchit;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
//        String fruit =in.next();
//        switch (fruit) {
//            case "Mango" -> System.out.println("King of fruits");
//            case "Apple" -> System.out.println("A sweet red fruits");
//            case "Orange" -> System.out.println("Round fruits");
//            case "Grapes" -> System.out.println("Small fruits");
//            default -> System.out.println("Please enter a valid fruit");
        int day=in.nextInt();
        switch (day){
//            case 1 -> System.out.println("Monday");
//            case 3 -> System.out.println("Tuesday");
//            case 4 -> System.out.println("Wednesday");
//            case 5 -> System.out.println("Thursday");
//            case 2 -> System.out.println("Friday");
//            case 6 -> System.out.println("Saturday");
//            case 7 -> System.out.println("Sunday");
            case 1,2,3,4,5-> System.out.println("Weekday");
            case 6,7-> System.out.println("Weekend");
            default -> System.out.println("Enter a valid Day");

        }
    }
}