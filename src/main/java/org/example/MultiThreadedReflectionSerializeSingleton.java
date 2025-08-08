package org.example;

import java.io.Serializable;

public class MultiThreadedReflectionSerializeSingleton  implements Serializable {



    private static  volatile   MultiThreadedReflectionSerializeSingleton instance = null;

    private MultiThreadedReflectionSerializeSingleton() {
        // Constructor is private to prevent instantiation
        if(instance!=null)
            throw  new RuntimeException();
        System.out.println("Contructor called Even though Object already created");
    }

    public static MultiThreadedReflectionSerializeSingleton getInstance() throws InterruptedException {

        if (instance == null) {

            Thread.sleep(5);

            synchronized (MultiThreadedReflectionSingelton.class) {

                if(instance==null)
                    instance = new MultiThreadedReflectionSerializeSingleton();


            }


        }

        return instance;
    }

    protected Object readResolve() throws InterruptedException {
        return getInstance();
    }




}
