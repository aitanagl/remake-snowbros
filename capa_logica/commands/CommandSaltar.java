package capa_logica.commands;
import capa_logica.entidades_juego.Jugador;

public class CommandSaltar implements Command {
//METODOS    
    public CommandSaltar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.saltar();
    }
}