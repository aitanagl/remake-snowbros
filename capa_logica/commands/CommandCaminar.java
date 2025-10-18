package capa_logica.commands;
import capa_logica.Direccion;
import capa_logica.entidades_juego.Jugador;

public class CommandCaminar implements Command {
//ATRIBUTOS
    Direccion direccion;
    
    public CommandCaminar(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.caminar(direccion);
    }
}