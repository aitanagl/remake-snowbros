package Juego;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;
import Juego.EntidadJuego;

import java.util.List;

import CapaDatos.MapeoPosiciones;

import java.util.HashMap;

public class ModoSupervivencia extends ModoDeJuego {
  protected int puntajeObjetivo;
  protected int oleadaActual;
  protected int tiempoEntreOleadas;
  protected float tiempoEsperaActual;
  protected boolean esperandoSiguienteOleada;
  protected boolean partidaTerminada;

  public ModoSupervivencia() {
    tiempoLimite = 0; // no tiene limite, solo contador
    tiempoEntreOleadas = 30; // segundos?
    puntajeObjetivo = 99999;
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

    // Si ya ganó o perdió, no seguimos
    if (debeTerminarPartida()) {
      partidaTerminada = true;
      System.out.println("Fin del modo supervivencia (jugador sin vidas o puntaje alcanzado)");
      return;
    }
    // Si estamos esperando para la siguiente oleada
    if (esperandoSiguienteOleada) {
      tiempoEsperaActual += deltaTime;
      if (tiempoEsperaActual >= tiempoEntreOleadas) {
        System.out.println("Revisando si se inicia oleada: esperando=" + esperandoSiguienteOleada + ", tiempo=" + tiempoEsperaActual);
        avanzarOleada();
      }
    }
  }

  private void avanzarOleada() {
    System.out.println("⚔️ Entró a avanzarOleada()");
    oleadaActual++;
    esperandoSiguienteOleada = false;
    tiempoEsperaActual = 0;

    System.out.println("⚔️ Iniciando oleada " + oleadaActual);

    if (nivelActualRef == null) {
      System.err.println("No hay nivel actual activo para agregar enemigos.");
      return;
    }

    // Cargamos los enemigos de la oleada (desde el archivo fijo)
    String rutaOleada = rutaNiveles.get(2);
    if (rutaOleada == null) {
      rutaOleada = "resources/Niveles/Oleada.txt";
      rutaNiveles.put(2, rutaOleada);
    }

    Nivel oleada = generadorNivel.crearNivel(2, this);

    // Agregamos las entidades de la oleada al nivel actual
    int agregados = 0;
    for (EntidadJuego e : oleada.obtenerMapeo().obtenerTodasLasEntidades()) {

      // Paso lógico
      nivelActualRef.agregarEntidad(e);
      e.setMapeoPosiciones(nivelActualRef.obtenerMapeo());
      e.agregarObserverMovimiento(nivelActualRef);

      // Encapsulado: registramos colisiones y notificación sin romper visibilidad
      nivelActualRef.registrarEnColisiones(e);
      nivelActualRef.notificarNuevaEntidad(e);

      agregados++;
    }

    System.out.println("✅ Oleada " + oleadaActual + " cargada con " + agregados + " enemigos.");
  }

  @Override
  public void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes) {
    if (partidaTerminada) return;

    // Si no quedan entidades relevantes, esperamos la siguiente oleada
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
  public float[] obtenerPosicionInicial() {
    // La posición inicial se puede definir según el diseño del nivel
    return new float[]{100, 250};
  }

  @Override
  public List<Enemigo> obtenerEnemigosNivelActual() {
    if (nivelActualRef == null || nivelActualRef.obtenerMapeo() == null)
      return java.util.Collections.emptyList();

    // Obtenemos todas las entidades del mapeo
    List<EntidadJuego> todas = nivelActualRef.obtenerMapeo().obtenerTodasLasEntidades();

    // Filtramos las que sean enemigos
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
    // Supervivencia NO cambia de nivel, solo de oleada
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
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getNivelInterno'");
  }
}
