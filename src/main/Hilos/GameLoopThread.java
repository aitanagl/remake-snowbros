package Hilos;

import Juego.ControladorJuego;
import javax.swing.SwingUtilities;

public class GameLoopThread extends Thread {
  private ControladorJuego controladorJuego;
  private volatile boolean ejecutando;
  private final int FPS = 60;
  private final long FRAME_TIME = 1000 / FPS;
  
  public GameLoopThread(ControladorJuego controlador) {
    this.controladorJuego = controlador;
    this.ejecutando = false;
    this.setName("GameLoop-Thread");
    this.setDaemon(true); 
  }
  
  @Override
  public void run() {
    ejecutando = true;
    long tiempoAnterior = System.currentTimeMillis();
    
    System.out.println("GameLoop run");
    while (ejecutando) {
      long tiempoActual = System.currentTimeMillis();
      float deltaTime = (tiempoActual - tiempoAnterior) / 1000.0f;
      
      if (controladorJuego != null) {
        controladorJuego.actualizar(deltaTime);
      }
      
      SwingUtilities.invokeLater(() -> {
        if (controladorJuego != null) {
          controladorJuego.repintar();
        }
      });
      
      tiempoAnterior = tiempoActual;
      
      try {
        Thread.sleep(FRAME_TIME);
      } catch (InterruptedException e) {
        System.out.println("GameLoop interrumpido");
        ejecutando = false;
      }
    }
    
    System.out.println("GameLoop detenido");
  }
  
  public void detener() {
    ejecutando = false;
    this.interrupt();
  }
  
  public boolean isEjecutando() {
    return ejecutando;
  }
}