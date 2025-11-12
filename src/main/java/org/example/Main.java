package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) {
        final int N = 5;
        Lock[] coberts = new ReentrantLock[N];
        for (int i = 0; i < N; i++) coberts[i] = new ReentrantLock();

        Filosof[] filosofs = new Filosof[N];
        for (int i = 0; i < N; i++) {
            Lock esquerra = coberts[i];
            Lock dreta = coberts[(i + 1) % N];
            filosofs[i] = new Filosof(i, esquerra, dreta);
            filosofs[i].start();
        }
    }
}
