package Juego.Nivel;

import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;
import Helpers.EntornoMovimiento;
import Interfaces.GestorCondicionesNivel;
import Juego.EntidadJuego;
import Observers.ObserverMovimiento;
import Observers.ObserverNivel;
import Observers.ObserverNuevasEntidades;
import Visitors.CollisionManager;

public class Nivel extends ObserverMovimiento implements DisparoListener,EntornoMovimiento {
    protected MapeoPosiciones mapeoEntidades;
    protected CollisionManager collisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    protected List<ObserverNivel> observadoresNivel; 
    protected List<ObserverNuevasEntidades> observerNuevasEntidades;
    protected int entidadesRestantes; //restantes para que se complete el nivel  
    protected GestorCondicionesNivel gestorCondiciones;
    
    public Nivel(int ancho, int alto, int cellSize, int numero){
        mapeoEntidades = new MapeoPosiciones(ancho, alto, cellSize);
        numeroNivel = numero;
        collisionManager = new CollisionManager(mapeoEntidades);
        observadoresNivel = new ArrayList<>();
        observerNuevasEntidades=new ArrayList<>();
    }
    
    public int getNumeroNivel(){
        return numeroNivel;
    }

    public void setNumeroNivel(int numero){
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
    public void agregarObserverNuevasEntidades(ObserverNuevasEntidades obs){
        observerNuevasEntidades.add(obs);
    }
    public void eliminarObserverNuevasEntidades(ObserverNuevasEntidades obs){
        observerNuevasEntidades.remove(obs);
    }
    
    private void notificarCambioNivel() {
        for(ObserverNivel observer : observadoresNivel) {
            observer.actualizarNumeroNivel(numeroNivel);
        }
    }

    public void setGestorCondiciones(GestorCondicionesNivel gestor) {
        this.gestorCondiciones = gestor;
    }
    
    public void agregarEntidad(EntidadJuego e){
        mapeoEntidades.agregarEntidad(e);
        if(e.isRelevanteEnPasajeDeNivel()){
            entidadesRestantes++;
        }
    }

    public void eliminarEntidad(EntidadJuego e){
        mapeoEntidades.limpiarEntidad(e);
        if(e.isRelevanteEnPasajeDeNivel()){
            entidadesRestantes--;

            // DELEGAMOS la decisión al gestor
            if(gestorCondiciones != null) {
                gestorCondiciones.onEntidadEliminada(e, entidadesRestantes);
            }
        }
    }

    public int getEntidadesRestantes() {
        return entidadesRestantes;
    }

    public void limpiarEntidades() {
        if (mapeoEntidades != null) {
            mapeoEntidades.clear();
        }
        if (collisionManager != null) {
            collisionManager.limpiar(); // si no existe, agregalo (ver abajo)
        }
        entidadesRestantes = 0;
        observadoresNivel.clear();
        observerNuevasEntidades.clear();
    }

    /*public boolean isJefeSpawned() {
        return jefeSpawned;
    }

    public void setJefeSpawned(boolean jefeSpawned) {
        this.jefeSpawned = jefeSpawned;
    }*/


    @Override
    public void actualizar() {
        //for (EntidadJuego e : mapeoEntidades.obtenerTodasLasEntidades()) {
            //e.actualizar();
        //}

        // 2. Verifica si hay que spawnear al jefe
        //verificarSpawnJefe();
    }

    /*private void verificarSpawnJefe() {
        if (jefeSpawned)
            return; // si ya se generó, no lo repitas

        if (!mapeoEntidades.hayEnemigosActivos()) {
            if(numeroNivel == 1 || numeroNivel == 2) {
                spawnearMoghera();
                jefeSpawned = true;
            }
            if(numeroNivel == 3) {
                spawnearKamakichi();
                jefeSpawned = true;
            }
        }
    }*/

    
    @Override
    public void actualizar(EntidadJuego ent) {
        ent.actualizarHitbox();
        collisionManager.checkColision(ent);
    }

    // Permite registrar una entidad nueva en el CollisionManager sin exponerlo
    public void registrarEnColisiones(EntidadJuego e) {
        if (collisionManager != null) {
            collisionManager.registrarEntidad(e);
        }
    }

    // Permite notificar a todos los observers que se agregó una entidad nueva
    public void notificarNuevaEntidad(EntidadJuego e) {
        for (ObserverNuevasEntidades obs : observerNuevasEntidades) {
            obs.agregarEntidadNueva(e);
        }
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

    @Override
    public void onDisparoCreado(EntidadJuego proyectil) {
        mapeoEntidades.agregarEntidad(proyectil);
        collisionManager.registrarEntidad(proyectil);
    
        proyectil.setMapeoPosiciones(mapeoEntidades);
    
        proyectil.agregarObserverMovimiento(this);
    
        for(ObserverNuevasEntidades obs : observerNuevasEntidades) {
            obs.agregarEntidadNueva(proyectil);
        }
    }

    @Override
    public boolean plataformaEn(float x, float y) {
        boolean res;
        for(EntidadJuego e: mapeoEntidades.obtenerEntidadesEnArea(x, y, 5, 5)){ 
            if(e.isSolido()){
                return true;
            }
        }
        return false;
    }
    
  
}