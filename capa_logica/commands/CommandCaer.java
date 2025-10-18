package capa_logica.commands;
import capa_logica.entidades_juego.Jugador;

public class CommandCaer implements Command {
//METODOS    
    public CommandCaer() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.caer();
    }
}