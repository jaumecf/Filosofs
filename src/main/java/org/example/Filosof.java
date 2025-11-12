package org.example;

import java.util.concurrent.locks.Lock;

class Filosof extends Thread {
    private final int id;
    private final Lock esquerra;
    private final Lock dreta;

    public Filosof(int id, Lock esquerra, Lock dreta) {
        this.id = id;
        this.esquerra = esquerra;
        this.dreta = dreta;
    }

    public void pensa() throws InterruptedException {
        System.out.println("Filòsof " + id + " està pensant.");
        Thread.sleep((int) (Math.random() * 1000));
    }

    public void menja() throws InterruptedException {
        System.out.println("Filòsof " + id + " està menjant 🍝");
        Thread.sleep((int) (Math.random() * 1000));
    }

    public void run() {
        try {
            while (true) {
                pensa();
                seccio_critica_amb_ordre_invers();
                //seccio_critica_amb_tryLock();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void seccio_critica_amb_ordre_invers() throws InterruptedException {
        // Evitem deadlock: el darrer filòsof agafa els coberts en ordre invers
        // Això ja basta per rompre la dinàmica i envitar el deadlock.
        if (id == 4) {
            dreta.lock();
            esquerra.lock();
        } else {
            esquerra.lock();
            dreta.lock();
        }
        //SECCIO CRÍTICA
        menja();

        esquerra.unlock();
        dreta.unlock();
    }
    public void seccio_critica_amb_tryLock() throws InterruptedException {

        // Evitem deadlock: utilitzant el try, per intentar agafar el primer lock (dreta), si l'agafa, intenta agafar el segon (esquerra).
        // Si agafam el segon, podem executar la secció crítica sense problema, en cas contrari alliberarem dins el finally la dreta
        if (dreta.tryLock()) {
            try {
                if (esquerra.tryLock()) {
                    try {
                        //SECCIO CRÍTICA
                        menja();
                    } finally {
                        esquerra.unlock();
                    }
                }
            } finally {
                dreta.unlock();
            }
        }
    }
}