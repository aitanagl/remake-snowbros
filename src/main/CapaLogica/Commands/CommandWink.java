package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandWink implements Command {

    public CommandWink() {}

    @Override
    public void execute(Jugador jugador) {
        jugador.bailar("Guiño");
    }
    
}
