package src.capa_logica.commands;
import src.entidades_juego.Personaje.Jugador;

public class CommandSaltar implements Command {
//METODOS    
    public CommandSaltar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.saltar();
    }
}