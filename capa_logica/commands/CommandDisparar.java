package capa_logica.commands;
import capa_logica.entidades_juego.Jugador;

public class CommandDisparar implements Command {
//METODOS    
    public CommandDisparar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.disparar();
    }
}