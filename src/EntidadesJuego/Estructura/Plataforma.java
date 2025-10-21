package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;

public class Plataforma extends Estructura{
    public Plataforma(float[] posiciones) {
        super(posiciones);
        solido=true;
        this.sprites = list;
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
