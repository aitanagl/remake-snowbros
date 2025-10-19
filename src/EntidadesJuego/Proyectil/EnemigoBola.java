package EntidadesJuego.Proyectil;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;

public class EnemigoBola extends Proyectil {
    protected Enemigo enemigo;
    protected int enemigosGolpeados;
    //agrego los atributos porque estaban en el diagrama pero no me cierran
    //habria que discutir por que necesito conocer un enemigo,
    //o llevar la cuenta de cuantos enemigos golpee

    public EnemigoBola() {

    }

    public void EnemigoBola(Enemigo enemigo) {

    }

    public void impactarJugador(Jugador jugador) {
        //por ejemplo:
        // jugador.serEmpujado();
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.morir();
    }

    /*
    public void impactarParedDestructible(ParedDestructible paredDestructible) {
        //TODO
    }
    */
}
