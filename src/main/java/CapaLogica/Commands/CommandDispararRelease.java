package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandDispararRelease implements Command {   
    public CommandDispararRelease() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.setDisparando(false);        
    }
}