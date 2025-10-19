package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.FabricaEntidades;
import Juego.nivel.GeneradorNivelClasico;
import Juego.nivel.Nivel;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class ModoClasico extends ModoDeJuego{
  protected int enemigosRestantes;
  protected FabricaEntidades fabrica;

  public ModoClasico(){
    fabrica=new FabricaEntidades();
    generadorNivel=new GeneradorNivelClasico(this,fabrica);
    nivelActual=1;
    rutaNiveles=new HashMap<>();
    rutaNiveles.put(1, "Niveles/PrimerNivelClasico.txt");

  }
  
  @Override
  public boolean verificarFin() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'verificarFin'");
  }

  @Override
  public void iniciar() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'iniciar'");
  }

  @Override
  public Nivel cargarNivel(int i) throws IOException {
    Nivel nivel=generadorNivel.crearNivel(i, this);
    return nivel;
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
