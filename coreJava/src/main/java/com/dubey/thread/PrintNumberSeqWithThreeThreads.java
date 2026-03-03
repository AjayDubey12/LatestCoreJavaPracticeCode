package com.dubey.thread;

public class PrintNumberSeqWithThreeThreads {
    public static void main(String[] args) {
        NumberPrinter printer= new NumberPrinter(21,3);

        Thread t1=new Thread(()->printer.printNumber(1));
        Thread t2=new Thread(()->printer.printNumber(2));
        Thread t3=new Thread(()->printer.printNumber(3));

        t1.start();
        t2.start();
        t3.start();
    }
}
