package Juego.Nivel;

import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Calabaza;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Helpers.EntornoMovimiento;
import Interfaces.GestorCondicionesNivel;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import Observers.ObserverMovimiento;
import Observers.ObserverNivel;
import Observers.ObserverNuevasEntidades;
import Visitors.CollisionManager;

public class Nivel extends EntornoMovimiento implements DisparoListener, ObserverMovimiento {
    protected MapeoPosiciones mapeoEntidades;
    protected CollisionManager collisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    protected List<ObserverNivel> observadoresNivel; 
    protected List<ObserverNuevasEntidades> observerNuevasEntidades;
    protected int entidadesRestantes; //restantes para que se complete el nivel  
    protected GestorCondicionesNivel gestorCondiciones;
    protected boolean calabazaAparecida;
    protected float tiempoAcumuladoCalabaza;
    protected float tiempoParaCalabaza;
    protected ModoDeJuego modoDeJuego;
    
    public Nivel(int ancho, int alto, int cellSize, int numero){
        mapeoEntidades = new MapeoPosiciones(ancho, alto, cellSize);
        numeroNivel = numero;
        collisionManager = new CollisionManager(mapeoEntidades);
        observadoresNivel = new ArrayList<>();
        observerNuevasEntidades=new ArrayList<>();
        
        this.calabazaAparecida = false;
        this.tiempoAcumuladoCalabaza = 0f;
        this.tiempoParaCalabaza = 10f; // 10 segundos
    }

    public void setModo(ModoDeJuego modo) {
        this.modoDeJuego = modo;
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
        for(EntidadJuego e: mapeoEntidades.obtenerEntidadesEnArea(x, y, 5, 5)){ 
            if(e.isSolido()){
                return true;
            }
        }
        return false;
    }
    
    @Override
    public float getAlturaPlataformaDebajo(Enemigo e){
        for(EntidadJuego entidad:mapeoEntidades.obtenerEntidadesEnArea(e.getPosX(), e.getPosY()+e.getAlto(),e.getAncho(),5)){
            if(entidad.isSolido()){
                return entidad.getPosY();
            }
        }
        return e.getPosY()+e.getAlto();
    }

    @Override
    public void actualizar() {}

    public void actualizar(float deltaTime) {
        // Actualizar sistema de spawn de calabazas
        if (!calabazaAparecida) {
            tiempoAcumuladoCalabaza += deltaTime;
            
            //System.out.println("Tiempo acumulado: " + tiempoAcumuladoCalabaza + "s / " + tiempoParaCalabaza + "s");
            
            if (tiempoAcumuladoCalabaza >= tiempoParaCalabaza) {
                calabazaAparecida = true;
                System.out.println("¡SPAWNEANDO CALABAZA!");
                aparecerCalabaza();
            }
        }
    }

    private void aparecerCalabaza() {
        Jugador jugador = Jugador.getInstance();
        if (jugador == null) {
            System.err.println("ERROR: Jugador es NULL, no se puede spawnear calabaza");
            return;
        }
        
        // Posición cerca del jugador pero no encima
        float offsetX = 100; // 100 píxeles a la derecha
        float offsetY = -50; // 50 píxeles arriba
        
        float[] nuevaPos = {
            jugador.getPosX() + offsetX, 
            jugador.getPosY() + offsetY
        };
        
        Calabaza calabaza = new Calabaza(nuevaPos);
        
        // IMPORTANTE: Registrar en el mapeo
        calabaza.setMapeoPosiciones(mapeoEntidades);
        agregarEntidad(calabaza);
        
        // Notificar a todos los observers (esto registra en la capa gráfica)
        for(ObserverNuevasEntidades obs : observerNuevasEntidades) {
            obs.agregarEntidadNueva(calabaza);
        }
        
        System.out.println("¡Calabaza spawneada en posición: [" + nuevaPos[0] + ", " + nuevaPos[1] + "]");
    }

    // ===== MÉTODOS AUXILIARES =====
    public void resetearSpawnCalabaza() {
        calabazaAparecida = false;
        tiempoAcumuladoCalabaza = 0f;
    }
    
    public void setTiempoParaCalabaza(float segundos) {
        this.tiempoParaCalabaza = segundos;
    }
    
    public boolean haSpawneadoCalabaza() {
        return calabazaAparecida;
    }

}