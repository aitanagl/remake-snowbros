package Helpers;

import Observers.ObserverHUD;
import javax.swing.Timer;

import EntidadesJuego.Personaje.Jugador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TimerManager {
  private static TimerManager instance;
  private Timer timer;
  private int segundosTranscurridos;
  private int limiteSegundos; // Para modo countdown
  private boolean modoCountdown; // true = decrecer, false = incrementar
  private ObserverHUD observerHUD;
  private boolean enPausa;
  
  private TimerManager() {
    segundosTranscurridos = 0;
    limiteSegundos = 300; // 5 minutos por defecto
    modoCountdown = false;
    enPausa = false;
  }
  
  public static TimerManager getInstance() {
    if (instance == null) {
      instance = new TimerManager();
    }
    return instance;
  }
  
  public void setObserverHUD(ObserverHUD hud) {
    this.observerHUD = hud;
  }
  

  public void iniciarTimer(boolean modoCountdown, int segundosIniciales) {
    this.modoCountdown = modoCountdown;
    
    if (modoCountdown) {
      this.segundosTranscurridos = segundosIniciales;
      this.limiteSegundos = segundosIniciales;
    } else {
      this.segundosTranscurridos = 0;
      this.limiteSegundos = segundosIniciales > 0 ? segundosIniciales : Integer.MAX_VALUE;
    }
    
    enPausa = false;
    
    // Crear el timer que se ejecuta cada segundo (1000 ms)
    timer = new Timer(1000, new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        if (!enPausa) {
          actualizarTiempo();
        }
      }
    });
      
    timer.start();
    actualizarDisplay();
    System.out.println("Timer iniciado: " + (modoCountdown ? "COUNTDOWN" : "COUNTUP") + " desde " + segundosIniciales + " segundos");
  }
  
  public void iniciarTimerIncremental() {
    iniciarTimer(false, 0);
  }

  public void iniciarTimerCountdown(int segundosIniciales) {
    iniciarTimer(true, segundosIniciales);
  }
  
  private void actualizarTiempo() {
    if (modoCountdown) {
      segundosTranscurridos--;
      
      // Verificar si llegó a 0
      if (segundosTranscurridos <= 0) {
        segundosTranscurridos = 0;
        detenerTimer();
        onTiempoAgotado();
      }
    }else {
      segundosTranscurridos++;
      
      // Verificar si llegó al límite (si hay uno)
      if (segundosTranscurridos >= limiteSegundos && limiteSegundos != Integer.MAX_VALUE) {
        detenerTimer();
        onTiempoAgotado();
      }
    }
      
    actualizarDisplay();
  }
  
  private void actualizarDisplay() {
    if (observerHUD != null) {
      observerHUD.actualizarTiempo(segundosTranscurridos);
    }
  }
  
  private void onTiempoAgotado() {
    System.out.println("¡Tiempo agotado!");
    Jugador jugador = Jugador.getInstance();
    jugador.morir();
  }
  
  public void pausar() {
    enPausa = true;
    System.out.println("Timer pausado en: " + formatearTiempo(segundosTranscurridos));
  }
  
  public void reanudar() {
    enPausa = false;
    System.out.println("Timer reanudado desde: " + formatearTiempo(segundosTranscurridos));
  }

  public void detenerTimer() {
    if (timer != null) {
      timer.stop();
      timer = null;
    }
    System.out.println("Timer detenido en: " + formatearTiempo(segundosTranscurridos));
  }
  
  public void reiniciar() {
    detenerTimer();
    if (modoCountdown) {
      iniciarTimerCountdown(limiteSegundos);
    } else {
      iniciarTimerIncremental();
    }
  }
  
  public void agregarTiempo(int segundos) {
    if (modoCountdown) {
      segundosTranscurridos += segundos;
      if (segundosTranscurridos > limiteSegundos) {
        segundosTranscurridos = limiteSegundos;
      }
    } else {
      segundosTranscurridos += segundos;
    }
    actualizarDisplay();
  }
  
  public void restarTiempo(int segundos) {
    segundosTranscurridos -= segundos;
    if (segundosTranscurridos < 0) {
      segundosTranscurridos = 0;
      if (modoCountdown) {
        detenerTimer();
        onTiempoAgotado();
      }
    }
    actualizarDisplay();
  }
  
  // Getters
  public int getSegundosTranscurridos() {
    return segundosTranscurridos;
  }
  
  public int getMinutos() {
    return segundosTranscurridos / 60;
  }
  
  public int getSegundos() {
    return segundosTranscurridos % 60;
  }
  
  public boolean isEnPausa() {
    return enPausa;
  }
  
  public boolean isModoCountdown() {
    return modoCountdown;
  }
  
  public boolean isActivo() {
    return timer != null && timer.isRunning();
  }
  
  public String formatearTiempo(int segundosTotales) {
    int minutos = segundosTotales / 60;
    int segundos = segundosTotales % 60;
    return String.format("%02d:%02d", minutos, segundos);
  }
  
  public String getTiempoFormateado() {
    return formatearTiempo(segundosTranscurridos);
  }
}