package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.Moghera;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;
import java.util.HashMap;
import java.util.List;

public class ModoClasico extends ModoDeJuego{
  protected int enemigosRestantes;
  protected FabricaEntidades fabrica;
  protected boolean quedanEnemigos = false;

  public ModoClasico(){
    fabrica= FabricaEntidades.getfabricaentidades();
    generadorNivel=new GeneradorNivelGeneral();
    nivelActual=1;
    rutaNiveles=new HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/NivelClasico1.txt");
    rutaNiveles.put(2, "resources/Niveles/NivelClasico2.txt");
    rutaNiveles.put(3, "resources/Niveles/NivelClasicoKamakichi.txt");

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
 /*public void verificarSpawnJefe(Nivel nivel) {
    if (nivel.isJefeSpawned()) 
      return; // evita spawnear dos veces

    if (!nivel.obtenerMapeo().hayEnemigosActivos()) {
        spawnearJefe(nivel);
    }
  }

  protected void spawnearJefe(Nivel nivel) {
      if (nivelActual == 1) {
        Moghera moghera = fabrica.crearMoghera(250, 180);
        moghera.setMapeoPosiciones(nivel.obtenerMapeo());
        nivel.obtenerMapeo().agregarEntidad(moghera);
        nivel.setJefeSpawned(true);
      }

      if (nivel.getObserverNuevasEntidades() != null)
          nivel.getObserverNuevasEntidades().nuevaEntidad(moghera);
  }*/
}
