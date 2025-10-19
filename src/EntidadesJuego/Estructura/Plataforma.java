package EntidadesJuego.Estructura;

import java.util.List;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;

public class Plataforma extends Estructura{
    public Plataforma(float x, float y) {
        super(x,y);
        solido=true;
    }
    
    public void colisionarCon(Jugador j){

    }

    public void colisionarCon(Enemigo e){

    }

    public void colisionarCon(PowerUp p){

    }

    public void colisionarCon(Plataforma p){

    }

    public void colisionarCon(Obstaculo o){

    }

    public void colisionarCon(Proyectil p){

    }
    
    public void actualizar(){

    }
    
    @Override
    public Sprite get_sprites() {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
    }
    public float get_pos_x(){
        return get_pos_x();
    }

    @Override
    public float get_pos_y() {
        return get_pos_y();
    }

}
