package capa_logica;

public interface ControladorJuego {

    public void iniciarPartida();
    public void pausar();
    public void reaundar();
    public void finalizarPartida();

    public teclaPresionada(KeyEvent keyevent);
}