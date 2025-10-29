package Hilos;

import EntidadesJuego.Personaje.Jugador;

public class HiloMovimiento extends Thread {
    private Jugador jugador;
    private volatile boolean corriendo = true;

    public HiloMovimiento(Jugador jugador) {
        this.jugador = jugador;
        setName("Hilo-Movimiento");
    }

    @Override
    public void run() {
        while (corriendo) {
            jugador.actualizar();
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void detener() {
        corriendo = false;
    }
}