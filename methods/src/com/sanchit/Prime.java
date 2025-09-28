package com.sanchit;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        System.out.println(isPrime(a));
    }
    static boolean isPrime(int a){
        if(a<=1) return false;
        int c=2;
        while(c*c<=a){
            if(a%c==0){
                return false;
            }
            c++;
        }
        return true;

    }
}
