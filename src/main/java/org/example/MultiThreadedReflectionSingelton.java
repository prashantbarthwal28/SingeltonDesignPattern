package org.example;

public class MultiThreadedReflectionSingelton {


    private static  volatile   MultiThreadedReflectionSingelton instance = null;

    private MultiThreadedReflectionSingelton() {
        // Constructor is private to prevent instantiation
        if(instance!=null)
                throw  new RuntimeException();
        System.out.println("Contructor called Even though Object already created");
    }

    public static MultiThreadedReflectionSingelton getInstance() throws InterruptedException {

        if (instance == null) {

            Thread.sleep(5);

            synchronized (MultiThreadedReflectionSingelton.class) {

                if(instance==null)
                    instance = new MultiThreadedReflectionSingelton();


            }


        }

        return instance;
    }

}
