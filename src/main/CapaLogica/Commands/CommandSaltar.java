package CapaLogica.Commands;
import EntidadesJuego.Personaje.*;

public class CommandSaltar implements Command {
//METODOS    
    public CommandSaltar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.saltar();
    }
}