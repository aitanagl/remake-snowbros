package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandRelease implements Command {   
    public CommandRelease() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.quieto();
    }
}