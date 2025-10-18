package capa_logica.commands;
import capa_logica.entidades_juego.Jugador;

public interface Command {
    void execute(Jugador jugador);
}