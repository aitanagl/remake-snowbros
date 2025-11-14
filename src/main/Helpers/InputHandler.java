package Helpers;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import Juego.ControladorJuego;

public class InputHandler implements KeyListener {

    private final ControladorJuego controladorJuego;

    public InputHandler(ControladorJuego controladorJuego) {
        this.controladorJuego = controladorJuego;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        controladorJuego.teclaPresionada(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
        controladorJuego.teclaSoltada(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e) {
        //controladorJuego.teclaTypeada(e.getKeyCode());
    }
}