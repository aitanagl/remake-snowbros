package Juego;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;

import java.util.List;

import java.util.HashMap;

public class ModoSupervivencia extends ModoDeJuego {
  protected int puntajeObjetivo;
  protected int oleadaActual;
  protected int tiempoEntreOleadas;
  protected float tiempoEsperaActual;
  protected boolean esperandoSiguienteOleada;
  protected boolean partidaTerminada;

  public ModoSupervivencia() {
    tiempoLimite = 0;
    tiempoEntreOleadas = 30;
    puntajeObjetivo = 999999;
    oleadaActual = 0;
    esperandoSiguienteOleada = false;
    partidaTerminada = false;
    tiempoEsperaActual = 0;

    generadorNivel = new GeneradorNivelGeneral();
    nivelActual = 1;
    rutaNiveles = new HashMap<>();

    rutaNiveles.put(1, "resources/Niveles/NivelSupervivencia1.txt");
    rutaNiveles.put(2, "resources/Niveles/Oleada.txt");
  }

  @Override
  public void iniciar(Nivel nivel) {
    this.nivelActualRef = nivel;
    this.partidaTerminada = false;
    this.oleadaActual = 0;
    this.esperandoSiguienteOleada = false;
    this.tiempoEsperaActual = 0;

    nivel.setGestorCondiciones(this);

    System.out.println("Iniciando modo supervivencia (Oleada 1)");
    avanzarOleada();
  }


  public void actualizar(float deltaTime) {
    if (partidaTerminada || nivelActualRef == null) return;

    if (debeTerminarPartida()) {
      partidaTerminada = true;
      return;
    }
    if (esperandoSiguienteOleada) {
      tiempoEsperaActual += deltaTime;
      if (tiempoEsperaActual >= tiempoEntreOleadas) {
        avanzarOleada();
      }
    }
  }

  private void avanzarOleada() {
    oleadaActual++;
    esperandoSiguienteOleada = false;
    tiempoEsperaActual = 0;

    if (nivelActualRef == null) {
      return;
    }

    String rutaOleada = rutaNiveles.get(2);
    if (rutaOleada == null) {
      rutaOleada = "resources/Niveles/Oleada.txt";
      rutaNiveles.put(2, rutaOleada);
    }

    Nivel oleada = generadorNivel.crearNivel(2, this);

    int agregados = 0;
    for (EntidadJuego e : oleada.obtenerMapeo().obtenerTodasLasEntidades()) {

      nivelActualRef.agregarEntidad(e);
      e.setMapeoPosiciones(nivelActualRef.obtenerMapeo());
      e.agregarObserverMovimiento(nivelActualRef);

      nivelActualRef.registrarEnColisiones(e);
      nivelActualRef.notificarNuevaEntidad(e);

      agregados++;
    }
  }

  @Override
  public void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes) {
    if (partidaTerminada) return;

    if (entidadesRestantes <= 0 && !esperandoSiguienteOleada) {
      esperandoSiguienteOleada = true;
      tiempoEsperaActual = 0;
      System.out.println("Oleada " + oleadaActual + " completada. Próxima en " + tiempoEntreOleadas + " segundos...");
    }
  }

  @Override
  public boolean verificarFin() {
    return debeTerminarPartida();
  }

  @Override
  public List<Enemigo> obtenerEnemigosNivelActual() {
    if (nivelActualRef == null || nivelActualRef.obtenerMapeo() == null)
      return java.util.Collections.emptyList();

    List<EntidadJuego> todas = nivelActualRef.obtenerMapeo().obtenerTodasLasEntidades();

    List<Enemigo> enemigos = new java.util.ArrayList<>();
    for (EntidadJuego e : todas) {
      if (e.isEntidadEnemigo())
        enemigos.add((Enemigo) e);
    }
    return enemigos;
  }

  @Override
  public int getNumeroNivelActual() {
    return nivelActual;
  }

  @Override
  public boolean debeAvanzarNivel() {
    return false;
  }

  @Override
  public boolean debeTerminarPartida() {
    Jugador jugador = Jugador.getInstance();
    return jugador.getVidas() <= 0 || jugador.getPuntaje() >= puntajeObjetivo;
  }

  @Override
  public void onTiempoActualizado(int segundosRestantes) {}

  @Override
  public void onPuntajeActualizado(int puntaje) {
    if (debeTerminarPartida()) {
      partidaTerminada = true;
    }
  }

  @Override
  public Nivel cargarNivel(int i) {
    if (i != 0) {
      Nivel nivel = generadorNivel.crearNivel(i, this);
      nivel.setGestorCondiciones(this);
      return nivel;
    } else {
      throw new IllegalArgumentException("El numero de nivel no puede ser 0");
    }
  }

  @Override
  public int getNivelInterno() {
    throw new UnsupportedOperationException("Unimplemented method 'getNivelInterno'");
  }
}
