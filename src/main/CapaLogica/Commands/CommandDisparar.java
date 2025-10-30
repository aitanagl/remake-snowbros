package CapaLogica.Commands;
import EntidadesJuego.Personaje.Jugador;

public class CommandDisparar implements Command {   
    public CommandDisparar() {
    }

    @Override
    public void execute(Jugador jugador) {
        if(!jugador.getDispare()) {
            jugador.disparar();
        }
    }
}