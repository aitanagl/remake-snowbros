package src.capa_logica.commands;
import src.entidades_juego.Personaje.Jugador;

public class CommandCaer implements Command {
//METODOS    
    public CommandCaer() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.caer();
    }
}