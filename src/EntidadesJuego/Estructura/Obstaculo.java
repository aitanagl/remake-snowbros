package EntidadesJuego.Estructura;


import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;

class Obstaculo extends Estructura {

    public Obstaculo(float x, float y, String ruta) {
        super(x, y);
        this.destructible = true;
    }

    @Override
    public void actualizar() {
        
    }

    @Override
    public float get_pos_x() {
        return get_pos_x();
    }
    @Override
    public float get_pos_y() {
        return get_pos_y();
    }

    @Override
    public Sprite get_sprites() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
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

}
