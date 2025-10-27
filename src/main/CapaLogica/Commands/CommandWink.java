package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.SoundManager;

public class CommandWink implements Command {

    public CommandWink() {}

    @Override
    public void execute(Jugador jugador) {
        jugador.bailar("Guiño");
    }
    
}
