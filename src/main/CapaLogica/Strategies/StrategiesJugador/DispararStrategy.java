package CapaLogica.Strategies.StrategiesJugador;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Juego.EntidadJuego;

public interface DispararStrategy {
    public abstract EntidadJuego ejecutar(Jugador jugador);
}