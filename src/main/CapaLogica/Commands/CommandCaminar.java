package CapaLogica.Commands;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;

public class CommandCaminar implements Command {
//ATRIBUTOS
    protected Direccion direccion;
    
    public CommandCaminar(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.caminar(direccion);
    }
}