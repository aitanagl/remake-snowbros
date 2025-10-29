package Juego.Nivel;

import CapaDatos.MapeoPosiciones;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;
import Observers.ObserverMovimiento;
import Observers.ObserverNivel;
import Visitors.CollisionManager;
import java.util.ArrayList;
import java.util.List;

public class Nivel extends ObserverMovimiento {
    protected MapeoPosiciones mapeoEntidades;
    protected CollisionManager collisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    protected List<ObserverNivel> observadoresNivel; 
    
    public Nivel(int ancho, int alto, int cellSize, int numero){
        mapeoEntidades = new MapeoPosiciones(ancho, alto, cellSize);
        numeroNivel = numero;
        collisionManager = new CollisionManager(mapeoEntidades);
        observadoresNivel = new ArrayList<>();
    }
    
    public int getNumeroNivel(){
        return numeroNivel;
    }
    
    public void setNumeroNivel(int numero) {
        this.numeroNivel = numero;
        notificarCambioNivel();
    }
    
    // Métodos para manejar observers
    public void agregarObserverNivel(ObserverNivel observer) {
        observadoresNivel.add(observer);
    }
    
    public void eliminarObserverNivel(ObserverNivel observer) {
        observadoresNivel.remove(observer);
    }
    
    private void notificarCambioNivel() {
        for(ObserverNivel observer : observadoresNivel) {
            observer.actualizarNumeroNivel(numeroNivel);
        }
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
        config = n;
    }
    
    public MapeoPosiciones obtenerMapeo(){
        return mapeoEntidades;
    }
}