package com.sanchit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Conditional {
    public static void main(String[] args) {
        /*
        Syntax of if statement
         */
        int salary=24000;
        if(salary>10000){
            salary+=2000;
        }else{
            salary+=1000;
        }
        System.out.println(salary);
    }
}