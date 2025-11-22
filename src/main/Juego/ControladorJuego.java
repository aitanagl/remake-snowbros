package Juego;

import java.util.List;

import EntidadesJuego.Personaje.Enemigo.Enemigo;

public interface ControladorJuego {

    public void iniciarPartida(String modo);
    public void pausar();
    public void reanudar();
    public void finalizarPartida();
    public void cargarNivel(int numero); //lo delega a modo de juego

    float convertirXLogicaAGrafica(float posLogica);
    float convertirYLogicaAGrafica(float posLogica);
    public float convertirXGraficaALogica(float posGrafica);
    public float convertirYGraficaALogica(float posGrafica);
    
    public void actualizar(float deltaTime); //deltaTime tiempo entre frames
    
    public EstadoJuego obtenerEstadoJuego();
    public float[] obtenerPosicionJugador();
    public List<Enemigo> obtenerEnemigos();
    public void desactivarEntidadesNivelActual();
    public int obtenerVidasJugador();
    public int obtenerPuntuacion(); 
    public int obtenerNivelActual();
    public void teclaPresionada(int keycode);
    public void teclaTypeada(int keycode);
    public void teclaSoltada(int keycode);
    public void seleccionarModo(ModoDeJuego modoDeJuego);
    public void repintar();
    public void reiniciarGameLoopThread();
    public ModoDeJuego getModoDeJuego();
    public void cargarNivelSolicitadoPorModo();
}