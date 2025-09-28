package com.sanchit;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        System.out.println(arms(a));
    }
    static boolean arms(int a){
        int temp=a;
        int b=0;
        int c=String.valueOf(a).length();

        while (temp>0){
            b+= (int) Math.pow(temp%10,c);
            temp/=10;
        }
        return b==a;
    }
}
