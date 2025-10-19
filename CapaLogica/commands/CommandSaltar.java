package CapaLogica.commands;
import EntidadesJuego.Personaje.Jugador;

public class CommandSaltar implements Command {
//METODOS    
    public CommandSaltar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.saltar();
    }
}