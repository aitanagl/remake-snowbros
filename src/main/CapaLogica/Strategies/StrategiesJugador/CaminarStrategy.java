package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;

public interface CaminarStrategy {
    public abstract void ejecutar(Jugador jugador, Direccion direccion);
}