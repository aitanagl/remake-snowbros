package capa_logica.commands;
import entidades_juego.Personaje.Jugador;

public class CommandSaltar implements Command {
//METODOS    
    public CommandSaltar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.saltar();
    }
}