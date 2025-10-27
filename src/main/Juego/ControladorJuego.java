package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import java.util.List;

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
    
    public void actualizar(float deltaTime); //deltaTime tiempre entre frames
    
    //getters utiles para la GUI, lo comentado sera util luego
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
    
}