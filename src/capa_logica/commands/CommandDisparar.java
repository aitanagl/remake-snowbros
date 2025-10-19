package src.capa_logica.commands;
import src.entidades_juego.Personaje.Jugador;

public class CommandDisparar implements Command {
//METODOS    
    public CommandDisparar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.disparar();
    }
}