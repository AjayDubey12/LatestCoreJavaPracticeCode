package com.dubey.test;

public class BreakTest {
    public static void main(String[] args) {
        int i = 1;
        if(i == 1) {
            //note break can only be used inside:
            //
            //loop (for, while, do-while)
            //
            //switch
           // break;
        }
        System.out.println("break");
    }
}