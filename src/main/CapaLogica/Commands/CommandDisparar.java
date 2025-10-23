package CapaLogica.Commands;
import EntidadesJuego.Personaje.Jugador;

public class CommandDisparar implements Command {
//METODOS    
    public CommandDisparar() {
    }

    @Override
    public void execute(Jugador jugador) {
        jugador.disparar();
    }
}