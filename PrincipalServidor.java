package view;

import java.util.concurrent.Semaphore;
import controller.ThreadServidor;

public class PrincipalServidor {
    public static void main(String[] args) {
        Semaphore s = new Semaphore(1);
        for (int i = 1; i <= 21; i++) {
            new ThreadServidor(i, s).start();
        }
    }
}
