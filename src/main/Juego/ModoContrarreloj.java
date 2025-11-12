package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;

import java.util.HashMap;
import java.util.List;

public class ModoContrarreloj extends ModoDeJuego{
  protected float tiempoLimite;
  protected float tiempoRestante;

  ModoContrarreloj(){
    tiempoLimite = 180;
    fabrica = FabricaEntidades.getfabricaentidades();
    generadorNivel = new GeneradorNivelGeneral();
    nivelActual = 1;
    rutaNiveles = new HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/NivelContrarreloj1.txt");
    rutaNiveles.put(2, "resources/Niveles/NivelContrarreloj2.txt");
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
