package capa_logica.commands;
import entidades_juego.Personaje.Jugador;

public class CommandDisparar implements Command {
//METODOS    
    public CommandDisparar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.disparar();
    }
}