package Hilos;

import Juego.ControladorJuego;
import javax.swing.SwingUtilities;

/**
 * ÚNICO HILO DEL JUEGO
 * Maneja toda la lógica del game loop en un solo lugar
 */
public class GameLoopThread extends Thread {
    private ControladorJuego controladorJuego;
    private volatile boolean ejecutando;
    private final int FPS = 60;
    private final long FRAME_TIME = 1000 / FPS;
    
    public GameLoopThread(ControladorJuego controlador) {
        this.controladorJuego = controlador;
        this.ejecutando = false;
        this.setName("GameLoop-Thread");
        this.setDaemon(true); // Se detiene automáticamente cuando termina la app
    }
    
    @Override
    public void run() {
        ejecutando = true;
        long tiempoAnterior = System.currentTimeMillis();
        
        System.out.println("✅ GameLoop iniciado");
        
        while (ejecutando) {
            long tiempoActual = System.currentTimeMillis();
            float deltaTime = (tiempoActual - tiempoAnterior) / 1000.0f;
            
            // ACTUALIZAR LÓGICA (en este hilo, NO en EDT)
            if (controladorJuego != null) {
                controladorJuego.actualizar(deltaTime);
            }
            
            // REPINTAR GUI (sí se encola en EDT)
            SwingUtilities.invokeLater(() -> {
                if (controladorJuego != null) {
                    controladorJuego.repintar();
                }
            });
            
            tiempoAnterior = tiempoActual;
            
            // Mantener 60 FPS
            try {
                Thread.sleep(FRAME_TIME);
            } catch (InterruptedException e) {
                System.out.println("⚠️ GameLoop interrumpido");
                ejecutando = false;
            }
        }
        
        System.out.println("❌ GameLoop detenido");
    }
    
    public void detener() {
        ejecutando = false;
        this.interrupt();
    }
    
    public boolean isEjecutando() {
        return ejecutando;
    }
}