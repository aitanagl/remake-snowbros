package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;

public interface DispararStrategy {
    public abstract void ejecutar(Jugador jugador);
}