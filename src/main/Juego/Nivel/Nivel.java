package Juego.Nivel;

import CapaDatos.MapeoPosiciones;
import Juego.EntidadJuego;
import Observers.ObserverMovimiento;
import Visitors.CollisionManager;
import java.util.List;

public class Nivel extends ObserverMovimiento {
    protected MapeoPosiciones mapeoEntidades;
    protected CollisionManager collisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    
    public Nivel(int ancho, int alto,int cellSize, int numero){
        mapeoEntidades=new MapeoPosiciones(ancho, alto, cellSize);
        numeroNivel=numero;
        collisionManager=new CollisionManager(mapeoEntidades);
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

    @Override
    public void actualizar() {
    }

    @Override
    public void actualizar(EntidadJuego ent) {
        ent.actualizarHitbox();
        mapeoEntidades.actualizarEntidad(ent);
        collisionManager.checkColision(ent);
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
    public MapeoPosiciones obtenerMapeo(){
        return mapeoEntidades;
    }

}
