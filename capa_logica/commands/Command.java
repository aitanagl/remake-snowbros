package capa_logica.commands;
import entidades_juego.Personaje.Jugador;

public interface Command {
    void execute(Jugador jugador);
}