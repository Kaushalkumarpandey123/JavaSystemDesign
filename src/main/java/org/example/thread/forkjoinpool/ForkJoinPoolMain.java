package org.example.thread.forkjoinpool;

import java.util.concurrent.ForkJoinPool;

public class ForkJoinPoolMain {
    public static void main(String[] args) {
        ForkJoinPool forkJoinPool = ForkJoinPool.commonPool();
        ForkJoinPool forkJoinPool1 = new ForkJoinPool(5);

        MyRecurciveAction myRecurciveAction = new MyRecurciveAction();
        forkJoinPool.invoke(myRecurciveAction);

    }
}
