package EntidadesJuego.PowerUp;

import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.Observer;

public class PowerUp extends EntidadJuego{

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.*;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.*;
//import src.entidades_juego.Estructura.Obstaculo;

  @Override
  public Sprite get_sprites() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
  }

    @Override
    public void actualizar() {
        
    }

    @Override
    public Object get_sprites() {
        return sprites;
    }

    @Override
    public float get_pos_x() {
        return get_pos_x();
    }
    @Override
    public int get_pos_y() {
        return get_pos_y();
    }

    @Override
    public void colisionarCon(Jugador j) {
    }

    @Override
    public void colisionarCon(Enemigo e) {
    }

    @Override
    public void colisionarCon(PowerUp p) {
    }

    @Override
    public void colisionarCon(Plataforma p) {
    }

    @Override
    public void colisionarCon(Obstaculo o) {
    }

    @Override
    public void colisionarCon(Proyectil p) {
    }

    @Override
    public void colisionarCon(src.Juego.Obstaculo o) {
    }

  @Override
  public void agregarObserver(Observer obs) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
  }
  
}
