package CapaLogica.commands;
import EntidadesJuego.Personaje.Jugador;

public interface Command {
    void execute(Jugador jugador);
}