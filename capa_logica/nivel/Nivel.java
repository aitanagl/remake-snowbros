package capa_logica.nivel;

import java.util.List;

import capa_datos.MapeoPosiciones;
import capa_logica.entidadesJuego.EntidadJuego;

public class Nivel {
    protected MapeoPosiciones mapeoEntidades;
    protected ColisionManager colisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    public Nivel(int ancho, int alto,int cellSize){
        mapeoEntidades=new MapeoPosiciones(ancho, alto, cellSize);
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
