package Observers;

public interface ObserverEstadoJugador extends  Observer {
    void actualizarPuntaje(int puntaje);
    void actualizarVidas(int vidas);
}
