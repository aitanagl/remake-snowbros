package src.capa_logica.commands;
import src.capa_logica.Direccion;
import src.entidades_juego.Personaje.Jugador;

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