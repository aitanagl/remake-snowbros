package CapaLogica.Commands;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;

public class CommandCaminar implements Command {
    protected Direccion direccion;
    
    public CommandCaminar(Direccion dir) {
        this.direccion = dir;
    }

    @Override
    public void execute(Jugador jugador) {
        /* if(jugador.getEstadoActual() != EstadoEntidad.MURIENDO) {
            jugador.caminar(direccion);
        } */
       jugador.caminar(direccion);
    }
}