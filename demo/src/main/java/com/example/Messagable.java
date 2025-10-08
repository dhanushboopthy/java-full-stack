package com.example;
public interface Messagable {
    void msg1();
    void msg2();
    default void msg3() {
        System.out.println("Default implementation of msg3");
    }
}
