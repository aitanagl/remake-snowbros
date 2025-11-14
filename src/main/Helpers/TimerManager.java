package Helpers;

import Observers.ObserverHUD;

import javax.swing.SwingUtilities;

import EntidadesJuego.Personaje.Jugador;

public class TimerManager {
  private static TimerManager instance;
  private Thread timerThread;
  private int segundosTranscurridos;
  private int limiteSegundos; // Para modo countdown
  private boolean modoCountdown; // true = decrecer, false = incrementar
  private ObserverHUD observerHUD;
  private boolean enPausa;
  private boolean activo;

  private TimerManager() {
    segundosTranscurridos = 0;
    limiteSegundos = 300; // 5 minutos por defecto
    modoCountdown = false;
    enPausa = false;
    activo = false;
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
    detenerTimer(); // Por si había uno anterior

    this.modoCountdown = modoCountdown;
    this.enPausa = false;
    this.activo = true;

    if (modoCountdown) {
      this.segundosTranscurridos = segundosIniciales;
      this.limiteSegundos = segundosIniciales;
    } else {
      this.segundosTranscurridos = 0;
      this.limiteSegundos = (segundosIniciales > 0) ? segundosIniciales : Integer.MAX_VALUE;
    }

    timerThread = new Thread(() -> {
      while (activo) {
        try {
          Thread.sleep(1000);

          if (!enPausa) {
            actualizarTiempo();
          }

        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          break;
        }
      }
    });

    timerThread.setDaemon(true); // Se cierra automáticamente al cerrar el juego
    timerThread.start();

    actualizarDisplay();
    System.out.println("Timer iniciado: " + (modoCountdown ? "COUNTDOWN" : "COUNTUP") + " desde " + segundosIniciales + " segundos");
  }

  public void iniciarTimerIncremental() {
    iniciarTimer(false, 0);
  }

  public void iniciarTimerCountdown(int segundosIniciales) {
    iniciarTimer(true, segundosIniciales);
  }

  private synchronized void actualizarTiempo() {
    if (modoCountdown) {
      segundosTranscurridos--;

      if (segundosTranscurridos <= 0) {
        segundosTranscurridos = 0;
        onTiempoAgotado();
      }
    } else {
      segundosTranscurridos += 0.016f;

      if (segundosTranscurridos >= limiteSegundos && limiteSegundos != Integer.MAX_VALUE) {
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
    detenerTimer();
    
    // Notificar al sistema principal en el hilo de Swing
    SwingUtilities.invokeLater(() -> {
      Jugador jugador = Jugador.getInstance();
      if (jugador != null) {
        jugador.morir();  // delega la muerte al propio jugador
      }
    });
  }


  public synchronized void pausar() {
    enPausa = true;
    System.out.println("Timer pausado en: " + formatearTiempo(segundosTranscurridos));
  }

  public synchronized void reanudar() {
    enPausa = false;
    System.out.println("Timer reanudado desde: " + formatearTiempo(segundosTranscurridos));
  }

  public synchronized void detenerTimer() {
    activo = false;
    if (timerThread != null && timerThread.isAlive()) {
      timerThread.interrupt();
      timerThread = null;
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
    segundosTranscurridos += segundos;
    if (modoCountdown && segundosTranscurridos > limiteSegundos) {
      segundosTranscurridos = limiteSegundos;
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
    return activo;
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
