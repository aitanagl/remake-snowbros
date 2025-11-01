package Hilos;

import EntidadesJuego.Proyectil.BolaDeNieve;
import Grafica.ConstantesVistas;

public class HiloProyectil implements Runnable {

  private volatile boolean corriendo = true;
  private BolaDeNieve proyectil;
  private int actualizaciones;
  private int maxActualizaciones;

  public HiloProyectil(BolaDeNieve proyectil) {
    this.proyectil = proyectil;
    actualizaciones = 0;
    this.maxActualizaciones = 200;
    
    Thread hilo = new Thread(this, "Hilo-Proyectil");
    hilo.start();
  }

  @Override
  public void run() {
    while (corriendo) {
      actualizaciones++;
      // Solo verifica condiciones de eliminación
      if (actualizaciones > maxActualizaciones) {
        proyectil.desaparecer();
        detener();
        break;
      }
      
      if (estaFueraDeVentana()) {
        proyectil.desaparecer();
        detener();
        break;
      }
      
      try {
        Thread.sleep(20);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
    }
  }

  private boolean estaFueraDeVentana() {
    return (proyectil.getPosX() < -50 || proyectil.getPosX() > ConstantesVistas.PANEL_ANCHO + 50 ||
            proyectil.getPosY() < -50 || proyectil.getPosY() > ConstantesVistas.PANEL_ALTO + 50);
  }

  public void detener() {
    corriendo = false;
  }
  
  public boolean estaCorriendo() {
    return corriendo;
  }

}