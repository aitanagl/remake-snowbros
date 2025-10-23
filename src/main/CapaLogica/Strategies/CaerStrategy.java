package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;

public interface CaerStrategy {
    public abstract void ejecutar(Jugador jugador);
}