package Juego;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivelGeneral;
import Juego.Nivel.Nivel;
import java.util.HashMap;
import java.util.List;

public class ModoClasico extends ModoDeJuego {
  protected int enemigosRestantes;
  protected FabricaEntidades fabrica;
  protected boolean quedanEnemigos = false;
  private FaseNivel faseActual = FaseNivel.NORMAL;
 

  public ModoClasico(){
    tiempoLimite = 0; // Sin limite de tiempo
    fabrica= FabricaEntidades.getfabricaentidades();
    generadorNivel=new GeneradorNivelGeneral();
    nivelActual=1;
    rutaNiveles=new HashMap<>();
    rutaNiveles.put(1, "resources/Niveles/NivelClasicoKamakichi.txt");
    rutaNiveles.put(5, "resources/Niveles/NivelClasico1.txt");
    rutaNiveles.put(101, "resources/Niveles/NivelClasicoMoghera.txt");

    rutaNiveles.put(2, "resources/Niveles/NivelClasico2.txt");
    rutaNiveles.put(102, "resources/Niveles/NivelClasicoMoghera.txt");

    rutaNiveles.put(3, "resources/Niveles/NivelClasico3.txt");
    rutaNiveles.put(103, "resources/Niveles/NivelClasicoKamakichi.txt");
  }
  
  @Override
  public boolean verificarFin() {
    return debeTerminarPartida();
  }

  @Override
  public void iniciar(Nivel nivel) {}
  
  @Override
  public List<Enemigo> obtenerEnemigosNivelActual() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'obtenerEnemigosNivelActual'");
  }

  @Override
  public int getNumeroNivelActual() {
    return nivelReal;
  }
  public int getNivelInterno() {
    return nivelInterno; 
  }

  @Override
  public boolean debeAvanzarNivel() {
    Nivel nivel = obtenerNivelActualInterno();
    return nivel != null && nivel.getEntidadesRestantes() == 0;
  }
  
  @Override
  public boolean debeTerminarPartida() {
    Jugador jugador = Jugador.getInstance();
    return jugador.getVidas() <= 0;
  }
  
  @Override
  public void onEntidadEliminada(EntidadJuego entidad, int entidadesRestantes) {
    if (entidadesRestantes != 0) 
      return;

    if (faseActual == FaseNivel.NORMAL) {
      faseActual = FaseNivel.JEFE;

      // determinar subnivel
      nivelInterno = switch (nivelReal) {
        case 1 -> 101;
        case 2 -> 102;
        case 3 -> 103;
        default -> throw new IllegalStateException("Nivel sin jefe");
      };

      notificarAvanceNivel();

      return;
    }
    if (faseActual == FaseNivel.JEFE) {
      faseActual = FaseNivel.NORMAL;

      nivelReal++;
      nivelInterno = nivelReal;

      notificarAvanceNivel();
    }
  }
  
  @Override
  public void onTiempoActualizado(int segundosRestantes) {}
  
  @Override
  public void onPuntajeActualizado(int puntaje) {}
  
  @Override
  public Nivel cargarNivel(int i) {
    if (i != 0) {
      Nivel nivel = generadorNivel.crearNivel(i, this);
      nivel.setGestorCondiciones(this); // IMPORTANTISIMO
      return nivel;
    } else {
      throw new IllegalArgumentException("El numero de nivel no puede ser 0");
    }
  }
  
  private Nivel obtenerNivelActualInterno() {
    return null;
  }
}
