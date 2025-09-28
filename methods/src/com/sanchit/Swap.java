package com.sanchit;

import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        System.out.print("Enter 2 number's: ");
        Scanner in=new Scanner(System.in);
        int a= in.nextInt();
        int b= in.nextInt();
        swap(a,b);
    }
    static int swap(int a, int b){
        int temp=a;
        a=b;
        b=temp;
        return a+b;

    }
}
