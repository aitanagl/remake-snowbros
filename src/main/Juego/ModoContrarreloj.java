package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.Nivel.Nivel;
import java.util.List;
import java.util.HashMap;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivelContrarreloj;

public class ModoContrarreloj extends ModoDeJuego{
  protected float tiempoLimite;
  protected float tiempoRestante;

  public ModoContrarreloj(){
    fabrica = FabricaEntidades.getfabricaentidades();
    generadorNivel = new GeneradorNivelContrarreloj(); // Usa el generador correcto
    nivelActual = 1;
    rutaNiveles = new HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/PrimerNivelContrarreloj.txt"); // Ruta del nivel
    rutaFondo = "src/main/resources/Assets/Sprites/fondo_contrareloj.png"; // Ruta del fondo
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
