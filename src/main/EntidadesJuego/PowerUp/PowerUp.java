package EntidadesJuego.PowerUp;

import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public abstract class PowerUp extends EntidadJuego{
  protected float tiempoDesaparicion;

  public PowerUp(float[] posiciones) {
    super(posiciones);
    inicializarAtributos();
    //TODO Auto-generated constructor stub
  }

//Metodos
  

  private void inicializarAtributos() {
    }

      public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoPowerUp(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

  public abstract void visitarJugador(Jugador jugador);

  /*@Override
  public void notificarObservers() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
  }

  @Override
  public void agregarObserver(Observer obs) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
  }
    */

  @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
         observadoresGrafico.add(o);;
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    @Override
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }

  public void actualizar() {
    //TODO
  }

  public void colisionarCon(EntidadJuego e){
    }
    public void colisionarCon(Enemigo otroEnemigo){
        //si enemigo es bola->falta modelar estado bola, umbral 
        //morir();
    }

    public void colisionarCon(Proyectil proyectil){
    }

    public void colisionarCon(PowerUp powerup){
        //nada
    }

    public void colisionarCon(Plataforma p) {
    }

    public void colisionarCon(Pared p) {
    }

    public void colisionarCon(Jugador j) {
    }
    
    public void colisionarCon(ParedDestructible p){
    }

    public void noHayColisiones() {}
  
}
