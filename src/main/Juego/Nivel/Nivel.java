package Juego.Nivel;

import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.Jefe;
import EntidadesJuego.Personaje.Enemigo.Kamakichi;
import EntidadesJuego.Personaje.Enemigo.Moghera;
import Juego.EntidadJuego;
import Observers.ObserverMovimiento;
import Observers.ObserverNivel;
import Observers.ObserverNuevasEntidades;
import Visitors.CollisionManager;

public class Nivel extends ObserverMovimiento implements DisparoListener {
    protected MapeoPosiciones mapeoEntidades;
    protected CollisionManager collisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    protected List<ObserverNivel> observadoresNivel; 
    protected List<ObserverNuevasEntidades> observerNuevasEntidades;
    protected int entidadesRestantes; //restantes para que se complete el nivel  
    private boolean jefeSpawned = false;
    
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
            if(entidadesRestantes==0){
                numeroNivel++;
                notificarCambioNivel();
            }
        }
        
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

    public boolean isJefeSpawned() {
        return jefeSpawned;
    }

    public void setJefeSpawned(boolean jefeSpawned) {
        this.jefeSpawned = jefeSpawned;
    }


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
}