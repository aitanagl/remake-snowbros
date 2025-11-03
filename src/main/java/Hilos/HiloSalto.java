package Hilos;

import EntidadesJuego.Personaje.Jugador;

public class HiloSalto extends Thread {
    private Jugador jugador;
    private volatile boolean corriendo = true;

    public HiloSalto(Jugador jugador) {
        this.jugador = jugador;
        setName("Hilo-Salto");
    }

    @Override
    public void run() {
        while (corriendo) {
            jugador.actualizar();
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void detener() {
        corriendo = false;
    }
}
