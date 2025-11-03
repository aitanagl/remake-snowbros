package Hilos;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import javax.swing.SwingUtilities;

public class HiloMovimientoEnemigo extends Thread {
    private Enemigo enemigo;
    private volatile boolean corriendo = true;
    private static final int TICK_RATE=50;

    public HiloMovimientoEnemigo(Enemigo enemigo) {
        this.enemigo = enemigo;
        setName("Hilo-Movimiento-" + enemigo.getClass().getSimpleName());
        setDaemon(true);
    }

    @Override
    public void run() {
        while (corriendo && enemigo.isActivo()) {
            // Actualizar lógica interna del enemigo
            enemigo.actualizar();
            enemigo.actualizarHitbox();
            // Notificar al observer gráfico en el EDT
            SwingUtilities.invokeLater(() -> {
                if(enemigo.isActivo()){
                    enemigo.notificarObserverGrafico();
                }
                
            });

            try {
                Thread.sleep(TICK_RATE); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void detener() {
        corriendo = false;
        interrupt();
    }
    public boolean estaCorriendo(){
        return corriendo && isAlive();
    }
}