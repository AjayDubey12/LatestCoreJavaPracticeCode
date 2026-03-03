package com.dubey.thread;

public class NumberPrinter {
    int limit;
    private int number = 1;
    private int turn = 1;

    private int totalNoOfThreads;


    public NumberPrinter(int limit,int totalNoOfThreads) {
        this.limit = limit;
        this.totalNoOfThreads=totalNoOfThreads;
    }

    public synchronized void printNumber(int threadId) {

        while (number < limit) {
            while (turn != threadId) {
                try {
                    wait();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }


            if (number > limit){
                break;
            }

            System.out.println(String.format("Thread-%d print number-%d", threadId, number++));
            //System.out.println("thread-"+threadId+" prints-"+number++);
            turn = turn % totalNoOfThreads + 1; //cycle through 1,2
            notifyAll();
        }

    }
}
