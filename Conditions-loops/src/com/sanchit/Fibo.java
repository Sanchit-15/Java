package com.sanchit;

import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int till=in.nextInt();
        int a=0,b=1;
        int c;
        for(int i=0;i<till;i++){
            c=a+b;
            System.out.print(a+" ");
            a=b;
            b=c;
        }
    }
}

