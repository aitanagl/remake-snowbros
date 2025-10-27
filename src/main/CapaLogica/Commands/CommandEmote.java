package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.SoundManager;

public class CommandEmote implements Command {

    public CommandEmote() {}

    @Override
    public void execute(Jugador jugador) {
        SoundManager.playSound("jetset", "jetSetEmote.wav");
        jugador.bailar();
    }
    
}
