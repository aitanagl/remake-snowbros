package Observers;
import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;
import EntidadesJuego.PowerUp.*;

public interface ObserverMuerte {
    public void muereJugador(Jugador jugador);
    //public void eliminarEntidad(EntidadJuego ent);
    //public void spawnearPocion(Pocion pocion);
}
