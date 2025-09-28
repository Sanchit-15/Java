package com.sanchit;

import java.util.Scanner;

public class nestedswitch {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int empId=in.nextInt();
        String departement=in.next();
        switch (empId){
            case 1:
                System.out.println("Rahul Chawla");
                break;
            case 2:
                System.out.println("Kunal Mishra");
                break;
            case 3:
                System.out.println("Emp number 3");
                switch (departement) {
                    case "Management" -> System.out.println("Management departement");
                    case "IT" -> System.out.println("IT Departement");
                    default -> System.out.println("No valid departement");
                }
            default:
                System.out.println("Enter correct Empid");
                break;
        }
    }
}
