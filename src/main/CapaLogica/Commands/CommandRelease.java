package CapaLogica.Commands;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Personaje.Jugador;

public class CommandRelease implements Command {   
    public CommandRelease() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
    }
}