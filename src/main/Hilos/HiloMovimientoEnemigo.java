package Hilos;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import CapaLogica.Direccion;
import java.util.Random;

import javax.swing.SwingUtilities;

public class HiloMovimientoEnemigo extends Thread {
    private Enemigo enemigo;
    private boolean corriendo = true;
    private Random random = new Random();

    public HiloMovimientoEnemigo(Enemigo enemigo) {
        this.enemigo = enemigo;
        setName("Hilo-Movimiento-" + enemigo.getClass().getSimpleName());
    }

    @Override
    public void run() {
        while (corriendo) {
            moverAleatorio();

            // Actualizar lógica interna del enemigo
            enemigo.actualizar();

            // Notificar al observer gráfico en el EDT
            SwingUtilities.invokeLater(() -> {
                enemigo.notificarObserverGrafico();
            });

            try {
                Thread.sleep(500); // cada medio segundo cambia de dirección
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void moverAleatorio() {
        // Cambiar dirección aleatoriamente
        if (random.nextBoolean()) {
            enemigo.setDireccionActual(Direccion.DERECHA);
            enemigo.setPosX(enemigo.getPosX() + enemigo.getVelocidadMovimiento());
        } else {
            enemigo.setDireccionActual(Direccion.IZQUIERDA);
            enemigo.setPosX(enemigo.getPosX() - enemigo.getVelocidadMovimiento());
        }

        System.out.println(enemigo.getClass().getSimpleName() + " se movió a " + enemigo.getPosX());
    }

    public void detener() {
        corriendo = false;
    }
}