package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandSaltarRelease implements Command {

    public CommandSaltarRelease() {}

    @Override
    public void execute(Jugador jugador) {
        jugador.setTrepando(false);
    }
    
}
