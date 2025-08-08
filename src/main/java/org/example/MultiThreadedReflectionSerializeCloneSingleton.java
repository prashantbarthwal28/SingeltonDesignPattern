package org.example;

import java.io.Serializable;

public class MultiThreadedReflectionSerializeCloneSingleton implements Serializable, Cloneable {



    private static  volatile   MultiThreadedReflectionSerializeCloneSingleton instance = null;

    private MultiThreadedReflectionSerializeCloneSingleton() {
        // Constructor is private to prevent instantiation
        if(instance!=null)
            throw  new RuntimeException();
        System.out.println("Contructor called Even though Object already created");
    }

    public static MultiThreadedReflectionSerializeCloneSingleton getInstance() throws InterruptedException {

        if (instance == null) {

            Thread.sleep(5);

            synchronized (MultiThreadedReflectionSingelton.class) {

                if(instance==null)
                    instance = new MultiThreadedReflectionSerializeCloneSingleton();


            }


        }

        return instance;
    }

    private Object readResolve() throws InterruptedException {
        return getInstance();
    }

    @Override
    public   Object clone() throws CloneNotSupportedException {
        throw  new CloneNotSupportedException();
    }


}
