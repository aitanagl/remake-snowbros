package capa_logica.commands;
import entidades_juego.Personaje.Jugador;

public class CommandCaer implements Command {
//METODOS    
    public CommandCaer() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.caer();
    }
}