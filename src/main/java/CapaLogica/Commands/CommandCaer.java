package CapaLogica.Commands;

import EntidadesJuego.Personaje.Jugador;

public class CommandCaer implements Command {
//METODOS    
    public CommandCaer() {
    }

    @Override
    public void execute(Jugador jugador) {
        System.out.println("commandcaer execute");
    }
}