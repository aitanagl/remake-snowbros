package CapaLogica.Commands;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;

public class CommandCaminar implements Command {
    protected Direccion direccion;
    
    public CommandCaminar(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public void execute(Jugador jugador) {
        /* if(jugador.getEstadoActual() != EstadoEntidad.MURIENDO) {
            jugador.caminar(direccion);
        } */
       jugador.caminar(direccion);
    }
}