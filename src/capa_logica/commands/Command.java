package src.capa_logica.commands;
import src.entidades_juego.Personaje.Jugador;

public interface Command {
    void execute(Jugador jugador);
}