package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivelClasico;
import Juego.Nivel.Nivel;
import java.util.HashMap;
import java.util.List;

public class ModoClasico extends ModoDeJuego{
  protected int enemigosRestantes;
  protected FabricaEntidades fabrica;

  public ModoClasico(){
    fabrica= FabricaEntidades.getfabricaentidades();
    generadorNivel=new GeneradorNivelClasico();
    nivelActual=1;
    rutaNiveles=new HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/PrimerNivelClasico.txt");
    rutaFondo = "src/main/resources/Assets/Sprites/fondo_niveles.png";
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
