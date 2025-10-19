package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class Bomba extends Proyectil {
    protected int radio;
    protected float tiempoExplosion;

    @Override
    protected void impactarJugador(Jugador jugador) {
        jugador.perderUnaVida();    
    }

    @Override
    public void impactarEnemigo(Enemigo enemigo) {
        //no afecta a los enemigos    
    }
    
}
