package capa_logica.commands;
import capa_logica.Direccion;
import entidades_juego.Personaje.Jugador;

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