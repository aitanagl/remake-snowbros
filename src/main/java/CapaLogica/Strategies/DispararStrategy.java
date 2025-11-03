package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;

public interface DispararStrategy {
    public abstract BolaDeNieve ejecutar(Jugador jugador);
}