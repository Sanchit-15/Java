package com.sanchit;

import java.util.Arrays;

public class passingNamefunc {
    public static void main(String[] args) {
        int [] arr ={3,4,5,6,7};
        change(arr);
        System.out.println(Arrays.toString(arr));

    }
    static void change(int[] arr){
        arr[0]=100;
    }
}
