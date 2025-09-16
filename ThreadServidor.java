package controller;

import java.util.concurrent.Semaphore;

public class ThreadServidor extends Thread {
    private int id, inicio, fim, transacao;
    private Semaphore s;

    public ThreadServidor(int id, Semaphore s) {
        this.id = id;
        this.s = s;
    }

    @Override
    public void run() {
        if (id % 3 == 1) {
            inicio = 200;
            fim = 1000;
            transacao = 1000;
            calculo();
            transacao();
            calculo();
            transacao();
        } else if (id % 3 == 2) {
            inicio = 500;
            fim = 1500;
            transacao = 1500;
            transacao3();
        } else {
            inicio = 1000;
            fim = 2000;
            transacao = 1500;
            transacao3();
        }
    }

    private void transacao3() {
        calculo();
        transacao();
        calculo();
        transacao();
        calculo();
        transacao();
    }

    private void calculo() {
        System.out.println("Thread " + id + " calculando");
        int tempo = (int)(Math.random() * (fim - inicio + 1)) + inicio;
        try { sleep(tempo); } catch (Exception e) { }
    }

    private void transacao() {
        try {
            s.acquire();
            System.out.println("Thread " + id + " INICIOU transação");
            sleep(transacao);
        } catch (Exception e) { }
        finally {
            System.out.println("Thread " + id + " TERMINOU transação");
            s.release();
        }
    }
}
