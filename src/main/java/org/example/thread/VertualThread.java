package org.example.thread;

public class VertualThread {

    public static void main(String[] args) throws InterruptedException {
       for (int i = 0; i < 1000; i++) {
           Thread.startVirtualThread(() -> {
               System.out.println("Virtual thread name : " + Thread.currentThread());
           });
        //   Thread.sleep(1000);
       }
    }

}
