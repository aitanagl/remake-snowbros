package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandCaminarRelease implements Command {   
    public CommandCaminarRelease() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.quieto();
    }
}