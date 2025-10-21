package EntidadesJuego.Estructura;

import java.util.List;
import Fabricas.Sprite;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;

public class Plataforma extends Estructura{
    public Plataforma(float x, float y, List<Sprite> list) {
        super(x,y);
        solido=true;
        this.sprites = list;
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
    public Object get_sprites(){
        return sprites;
    }
    public int get_pos_x(){
        return get_pos_x();
    }

    @Override
    public int get_pos_y() {
        return get_pos_y();
    }

    @Override
    public void colisionarCon(src.Juego.Obstaculo o) {
    }

}
