package com.sanchit;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        sum(); thorugh function calling
        int ans=sum2();
        System.out.println(ans);
        /*
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1=in.nextInt();
        System.out.print("Enter number 2: ");
        int num2=in.nextInt();
        int sum=num1+num2;
        System.out.println("The Sum = "+ sum);
        simple creating
         */
    }//return integer type
    static int sum2(){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1=in.nextInt();
        System.out.print("Enter number 2: ");
        int num2=in.nextInt();
        return num1+num2;
    }
    static void sum(){//dont return anything
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int num1=in.nextInt();
        System.out.print("Enter number 2: ");
        int num2=in.nextInt();
        int sum=num1+num2;
        System.out.println("The Sum = "+ sum);
    }
}