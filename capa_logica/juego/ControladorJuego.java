package capa_logica.juego;

import java.awt.event.KeyEvent;

public interface ControladorJuego {

    public void iniciarPartida();
    public void pausar();
    public void reaundar();
    public void finalizarPartida();

    public void teclaPresionada(KeyEvent keyevent);
}