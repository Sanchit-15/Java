package com.sanchit;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("My name is Sanchit");
        Scanner input  = new Scanner(System.in);
        System.out.println(input.nextInt());//For number input
        System.out.println(input.next());//for string input but only upto first space
        System.out.println(input.nextLine());//for string input fully
    }
}