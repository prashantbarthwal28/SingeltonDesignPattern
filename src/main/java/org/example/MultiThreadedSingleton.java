package org.example;

public class MultiThreadedSingleton {

    private static  volatile   MultiThreadedSingleton instance = null;

    private MultiThreadedSingleton() {
        // Constructor is private to prevent instantiation
    }

    public static MultiThreadedSingleton getInstance() throws InterruptedException {

        if (instance == null) {

            Thread.sleep(5);

            synchronized (MultiThreadedSingleton.class) {

                if(instance==null)
                    instance = new MultiThreadedSingleton();


            }


        }

        return instance;
    }


}
