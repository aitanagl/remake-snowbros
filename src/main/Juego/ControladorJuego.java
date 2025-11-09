package Juego;

import java.util.List;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;

public interface ControladorJuego {

    public void iniciarPartida();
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
    //public List<Proyectiles> obtenerProyectiles();
    public List<PowerUp> obtenerPowerUps();
    public int obtenerVidasJugador();
    public int obtenerPuntuacion(); 
    public int obtenerNivelActual();
    public void teclaPresionada(int keycode);
    public void teclaTypeada(int keycode);
    public void teclaSoltada(int keycode);
    public void seleccionarModo(ModoDeJuego modoDeJuego);
    public void repintar();
    public ModoDeJuego getModoJuego();
    
}