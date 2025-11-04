package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandEmote implements Command {

    public CommandEmote() {}

    @Override
    public void execute(Jugador jugador) {
        jugador.bailar("Emote1");
    }
    
}
