package com.sanchit;

public class Overloading {/*we can 2 function with same name but they should
 have different parameters like differt kind or not same numbers*/
    public static void main(String[] args) {
//        int ans=fun(12,15); return first fun
        int ans=fun(12,13,14);// return second fun
        System.out.println(ans);
    }
    static int fun(int a,int b){
        return a+b;

    }
    static int fun(int a, int b,int c){
        return a+b+c;
    }
}
