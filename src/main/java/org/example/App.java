package org.example;


import java.io.*;
import java.lang.reflect.Constructor;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App {

    public static void main(String[] args) throws InterruptedException, FileNotFoundException {

        //BASIC Singleton
      /*  BasicSingleton s1 = BasicSingleton.getInstance();
        BasicSingleton s2 = BasicSingleton.getInstance();
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());
        System.out.println("Same instance? " + (s1 == s2));
*/

        //Multithreaded Singleton Failure

        Runnable task1 = () -> {
            BasicSingleton s1 = null;
            try {
                s1 = BasicSingleton.getInstance();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 1: hashCode = " + s1.hashCode());
        };

        Runnable task2 = () -> {
            BasicSingleton s2 = null;
            try {
                s2 = BasicSingleton.getInstance();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 2: hashCode = " + s2.hashCode());
        };

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();


        //Multithreading singleton Synchronized
        Runnable task3 = () -> {
            MultiThreadedSingleton s1 = null;
            try {
                s1 = MultiThreadedSingleton.getInstance();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread  3 Multithreaded: hashCode = " + s1.hashCode());
        };

        Runnable task4 = () -> {
            MultiThreadedSingleton s2 = null;
            try {
                s2 = MultiThreadedSingleton.getInstance();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 4 Multithreaded:  hashCode = " + s2.hashCode());
        };

        Thread thread3 = new Thread(task3);
        Thread thread4 = new Thread(task4);

        thread3.start();
        thread4.start();


        // Breaking Singleton using reflection

        MultiThreadedSingleton instance1 = MultiThreadedSingleton.getInstance();
        try {
            Constructor<MultiThreadedSingleton> constructor = MultiThreadedSingleton.class.getDeclaredConstructor();
            constructor.setAccessible(true);

            MultiThreadedSingleton instance2 = constructor.newInstance();
            System.out.println(" Reflection util " + instance2.hashCode());
            System.out.println(" Reflection util " + instance1.hashCode());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        //Serialznlw

        MultiThreadedReflectionSerializeSingleton instance5 = MultiThreadedReflectionSerializeSingleton.getInstance();

        // Serialize to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("singleton.ser"))) {
            oos.writeObject(instance5);
            System.out.println("Serialized: " + instance5.hashCode());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Deserialize from file
        MultiThreadedReflectionSerializeSingleton instance6 = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("singleton.ser"))) {
            instance6 = (MultiThreadedReflectionSerializeSingleton) ois.readObject();
            System.out.println("Deserialized: " + instance6.hashCode());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Check if same instance
        System.out.println("Same instance? " + (instance5 == instance6));

        //Cloning
        MultiThreadedReflectionSerializeCloneSingleton multiThreadedReflectionSerializeCloneSingleton=null;


            try {
                multiThreadedReflectionSerializeCloneSingleton = MultiThreadedReflectionSerializeCloneSingleton.getInstance();
            } catch (InterruptedException e) {
                System.out.println("Exception Occured");
            }


        MultiThreadedReflectionSerializeCloneSingleton multiThreadedReflectionSerializeCloneSingletonClone;


            try {
                multiThreadedReflectionSerializeCloneSingletonClone = (MultiThreadedReflectionSerializeCloneSingleton) multiThreadedReflectionSerializeCloneSingleton.clone();
            } catch (CloneNotSupportedException e) {
                System.out.println("Exception Occured");
            }

        //System.out.println(multiThreadedReflectionSerializeCloneSingleton.hashCode());
        //System.out.println(multiThreadedReflectionSerializeCloneSingletonClone.hashCode());





        //Enum Singelton

        EnumSingleton instanceEnum1=  EnumSingleton.INSTANCE;
        EnumSingleton instanceEnum2=  EnumSingleton.INSTANCE;
        System.out.println("Enum Singleton");
        System.out.println(instanceEnum1.hashCode());
        System.out.println(instanceEnum2.hashCode());


    }









}
