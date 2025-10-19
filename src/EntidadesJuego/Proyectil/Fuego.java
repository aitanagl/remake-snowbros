package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class Fuego extends Proyectil {
    protected float alcance;

    public Fuego() {
        //TODO
    }

    @Override
    protected void impactarJugador(Jugador jugador) {
        jugador.perderUnaVida();
    }

    @Override
    public void impactarEnemigo(Enemigo enemigo) {
        //no le hace nada a los enemigos
    }
    
}
