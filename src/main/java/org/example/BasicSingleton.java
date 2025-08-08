package org.example;

import java.util.Objects;
import java.util.*;

public class BasicSingleton {

    private static BasicSingleton instance = null;

    private BasicSingleton() {
        // Constructor is private to prevent instantiation
    }

    public static BasicSingleton getInstance() throws InterruptedException {
        if (instance == null) {
            Thread.sleep(5);
            instance = new BasicSingleton();
        }
        return instance;
    }
}
