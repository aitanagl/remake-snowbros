package src.Juego.nivel;

import java.util.List;

import src.Juego.EntidadJuego;
import src.capa_datos.MapeoPosiciones;

public class Nivel {
    protected MapeoPosiciones mapeoEntidades;
    protected ColisionManager colisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    public Nivel(int ancho, int alto,int cellSize, int numero){
        mapeoEntidades=new MapeoPosiciones(ancho, alto, cellSize);
        numeroNivel=numero;
    }
    public int getNumeroNivel(){
        return numeroNivel;
    }
    public void agregarEntidad(EntidadJuego e){
        mapeoEntidades.agregarEntidad(e);
    }
    public void eliminarEntidad(EntidadJuego e){
        mapeoEntidades.eliminarEntidad(e);
    }
    public List<EntidadJuego> obtenerEntidadesEn(float x, float y) {
        return mapeoEntidades.obtenerEntidadesEn(x, y);
    }

    public List<EntidadJuego> obtenerEntidadesEnArea(float x, float y, float ancho, float alto) {
        return mapeoEntidades.obtenerEntidadesEnArea(x, y, ancho, alto);
    }

    public ConfiguracionNivel getConfiguracion() {
        return config;
    }
    
    public void setConfig(ConfiguracionNivel n){
        config=n;
    }
    //public void generarPowerUps(){}

}
