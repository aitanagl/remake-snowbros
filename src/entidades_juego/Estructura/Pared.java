package src.entidades_juego.Estructura;


import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.Personaje.Enemigo.Enemigo;
import src.entidades_juego.PowerUp.PowerUp;

public class Pared extends Estructura{

    public Pared(float x, float y){
        super(x, y);
        solido=true;
        destructible=false;
    }
    @Override
    public void actualizar() {
    }

    @Override
    public Object get_sprites() {
        return sprites;
    }

    @Override
    public int get_pos_x() {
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
    
}
