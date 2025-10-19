package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class BolaDeNieve extends Proyectil {

    public BolaDeNieve() {
        //TO DO
    }

    @Override
    protected void impactarJugador(Jugador jugador) {
        //al jugador no le hace nada
    }

    @Override
    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.aumentarNieve(danio);
    }
    
}
