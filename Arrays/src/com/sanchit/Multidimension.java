package com.sanchit;

import java.util.Arrays;
import java.util.Scanner;

public class Multidimension {
    public static void main(String[] args) {
//        int[][] arr=new int[3][];//2d array no neccesity to define the columms they can vary for each particular row
//        int[][] arr={
//                {1,2,3},
//                {4,5,6},
//                {7,8,9}
//        };//this is the way to define the array like when writing
        Scanner in=new Scanner(System.in);
        int[][] arr=new int[3][3];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                arr[i][j]=in.nextInt();
            }
        }
        for (int[] ints : arr) {
            System.out.println(Arrays.toString(ints));
        }

    }
}
