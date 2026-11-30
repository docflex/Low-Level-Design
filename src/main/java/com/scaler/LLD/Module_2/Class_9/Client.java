package com.scaler.LLD.Module_2.Class_9;

/** Car composes its Engine: the client never sees or creates an Engine. */
public class Client {
    public static void main(String[] args) {
        Car car = new Car(); // Sample
        System.out.println(car.start());
    }
}
