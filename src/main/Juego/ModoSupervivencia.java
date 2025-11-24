package Juego;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;

public class ModoSupervivencia extends ModoDeJuego {
  protected int puntajeObjetivo;
  protected int oleadaActual;
  protected int tiempoEntreOleadas;
  protected float tiempoEsperaActual;
  protected boolean esperandoSiguienteOleada;
  protected boolean partidaTerminada;
  private Random random;
  private List<Integer> idsOleadas;
  public ModoSupervivencia() {
    tiempoLimite = 0;
    tiempoEntreOleadas = 3;
    puntajeObjetivo = 999999;
    oleadaActual = 0;
    esperandoSiguienteOleada = false;
    partidaTerminada = false;
    tiempoEsperaActual = 0;

    generadorNivel = new GeneradorNivelGeneral();
    nivelActual = 1;
    rutaNiveles = new HashMap<>();
    idsOleadas=new ArrayList<>();
    random= new Random();
    rutaNiveles.put(1, "resources/Niveles/NivelSupervivencia1.txt");
    rutaNiveles.put(2, "resources/Niveles/Oleada.txt");
    rutaNiveles.put(3,"resources/Niveles/Oleada1.txt");
    rutaNiveles.put(4,"resources/Niveles/Oleada2.txt");
    idsOleadas.add(2);
    idsOleadas.add(3);
    idsOleadas.add(4);

  }

  @Override
  public void iniciar(Nivel nivel) {
    this.nivelActualRef = nivel;
    this.partidaTerminada = false;
    this.oleadaActual = 0;
    this.esperandoSiguienteOleada = false;
    this.tiempoEsperaActual = 0;

    nivel.setGestorCondiciones(this);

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

    int indiceRandom=random.nextInt(idsOleadas.size());
    int idNivelSeleccionado=idsOleadas.get(indiceRandom);


    Nivel oleada = generadorNivel.crearNivel(idNivelSeleccionado, this);

    for (EntidadJuego e : oleada.obtenerMapeo().obtenerTodasLasEntidades()) {

      nivelActualRef.agregarEntidad(e);
      e.setDisparoListener(nivelActualRef);

      e.setMapeoPosiciones(nivelActualRef.obtenerMapeo());
      e.agregarObserverMovimiento(nivelActualRef);

      nivelActualRef.registrarEnColisiones(e);
      nivelActualRef.notificarNuevaEntidad(e);
    }
  }

  @Override
  public void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes) {
    if (partidaTerminada) return;

    if (entidadesRestantes <= 0 && !esperandoSiguienteOleada) {
      esperandoSiguienteOleada = true;
      tiempoEsperaActual = 0;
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
