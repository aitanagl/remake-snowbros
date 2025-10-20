package Juego;

import java.io.IOException;
import java.util.List;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import Juego.Nivel.Nivel;

public interface ControladorJuego {

    public void iniciarPartida();
    public void pausar();
    public void reaundar();
    public void finalizarPartida();
    public void cargarNivel(int numero) throws IOException; //lo delega a modo de juego

    float[] convertirLogicaAGrafica(float[] posLogica);
    public float[] convertirGraficaALogica(float[] posGrafica);
    
    public void actualizar(float deltaTime); //deltaTime tiempre entre frames
    
    //getters utiles para la GUI, lo comentado sera util luego
    public EstadoJuego obtenerEstadoJuego();
    public float[] obtenerPosicionJugador();
    public List<Enemigo> obtenerEnemigos();
    //public List<Proyectiles> obtenerProyectiles();
    public List<PowerUp> obtenerPowerUps();
    public int obtenerVidasJugador();
    public int obtenerPuntuacion(); 
    public Nivel obtenerNivelActual();
    public void teclaPresionada(int keycode);
    
}