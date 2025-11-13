package Juego;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;
import java.util.List;

public class ModoSupervivencia extends ModoDeJuego {
  protected int puntajeObjetivo;
  protected int oleadaActual;

  public ModoSupervivencia(){
    tiempoLimite = 0; // Sin limite de tiempo
    puntajeObjetivo = 99999;
    oleadaActual = 1;
    generadorNivel=new GeneradorNivelGeneral();
    nivelActual=1;
    rutaNiveles=new java.util.HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/NivelSupervivencia1.txt");
  }

  @Override
  public boolean verificarFin() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'verificarFin'");
  }

  @Override
  public void iniciar(Nivel nivel) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'iniciar'");
  }

  @Override
  public float[] obtenerPosicionInicial() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtenerPosicionInicial'");
  }

  @Override
  public List<Enemigo> obtenerEnemigosNivelActual() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtenerEnemigosNivelActual'");
  }

  @Override
  public int getNumeroNivelActual() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getNumeroNivelActual'");
  }

  @Override
  public boolean debeAvanzarNivel() {
    // Supervivencia NO cambia de nivel
    return false;
  }
  
  @Override
  public boolean debeTerminarPartida() {
    // Termina cuando se alcanza el puntaje objetivo
    Jugador jugador = Jugador.getInstance();
    return jugador.getPuntaje() >= puntajeObjetivo || jugador.getVidas() <= 0;
  }
  
  @Override
  public void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes) {
    // Supervivencia no avanza de nivel
    //generar nuevas oleadas de enemigos?
  }
  
  @Override
  public void onTiempoActualizado(int segundosRestantes) {
    // No usa tiempo
  }
  
  @Override
  public void onPuntajeActualizado(int puntaje) {
    if(debeTerminarPartida()) {
      // Notificar victoria
    }
  }
  
  @Override
  public Nivel cargarNivel(int i) {
    if(i != 0){
      Nivel nivel = generadorNivel.crearNivel(i, this);
      nivel.setGestorCondiciones(this);
      return nivel;
    } else {
      throw new IllegalArgumentException("El numero de nivel no puede ser 0");
    }
  }
}
