package CapaLogica.Commands;
import EntidadesJuego.Personaje.Jugador;

public interface Command {
    void execute(Jugador jugador);
}