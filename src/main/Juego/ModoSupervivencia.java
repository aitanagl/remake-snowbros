package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.Nivel.GeneradorNivelClasico;
import Juego.Nivel.Nivel;
import java.util.List;

public class ModoSupervivencia extends ModoDeJuego{
  protected int puntajeObjetivo;
  protected int oleadaActual;

  public ModoSupervivencia(){
    puntajeObjetivo = 99999;
    oleadaActual = 1;
    generadorNivel=new GeneradorNivelClasico();
    nivelActual=1;
    rutaNiveles=new java.util.HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/NivelSupervivencia1.txt");
    rutaNiveles.put(2, "resources/Niveles/NivelSupervivencia2.txt");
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
  public Nivel cargarNivel(int i) {
    if(i!=0){
      Nivel nivel=generadorNivel.crearNivel(i, this);
      return nivel;
    } else throw new IllegalArgumentException("El numero de nivel no puede ser 0");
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


  
}
