package Observers;

import EntidadesJuego.Personaje.Jugador;

public interface ObserverEstadoJugador {
    void actualizarPuntaje(int puntaje);
    void actualizarVidas(int vidas);
}
