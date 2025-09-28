package com.sanchit;

import java.util.Scanner;

public class numbofocc {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number you want to check the number: ");
        long a=in.nextLong();
        System.out.print("Enter the number you want to check for occurence: ");
        int b=in.nextInt();
        int count=0;
        while(a!=0){
            if(b==a%10){
                count++;
            }
            a=a/10;
        }
        if(count!=0) {
            System.out.println(count);
        }else{
            System.out.println("NO number found");
        }
    }
}
