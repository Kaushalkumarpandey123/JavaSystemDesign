package org.example.thread.forkjoinpool;

import java.util.concurrent.RecursiveAction;

public class MyRecurciveAction extends RecursiveAction {
    @Override
    protected void compute() {
        System.out.println("This is the MyRecurciveAction.");
    }
}
