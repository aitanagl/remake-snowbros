package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;

public class Plataforma extends Estructura{
    protected Sprite spriteActual = new Sprite("Assets/Sprites/Estructuras/plataforma.png");
    public Plataforma(float[] posiciones) {
        super(posiciones);
        solido=true;
    }

    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

//Metodos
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
}
