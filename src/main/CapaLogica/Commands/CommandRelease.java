package CapaLogica.Commands;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Personaje.Jugador;

public class CommandRelease implements Command {   
    public CommandRelease() {
    }

    @Override
    public void execute(Jugador j) {
        // Solo volver a QUIETO si está en el suelo y no está haciendo otra acción
        if (j.isEnSuelo() && 
            (j.getEstadoActual() == ClaveSkinsEntidad.CAMINANDO)) {
            j.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
        }
    }
}