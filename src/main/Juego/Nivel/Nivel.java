package Juego.Nivel;

import java.util.ArrayList;
import java.util.List;

import CapaDatos.MapeoPosiciones;
import EntidadesJuego.Personaje.Enemigo.Calabaza;
import EntidadesJuego.Personaje.Enemigo.Fantasma;
import Fabricas.FabricaEntidades;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;
import Interfaces.GestorCondicionesNivel;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import Observers.ObserverMovimiento;
import Observers.ObserverNivel;
import Observers.ObserverNuevasEntidades;
import Visitors.ColisionManager;

public class Nivel implements DisparoListener, ObserverMovimiento {
    protected MapeoPosiciones mapeoEntidades;
    protected ModoDeJuego modoDeJuego;
    protected ColisionManager collisionManager;
    protected ConfiguracionNivel config;
    protected float[] puntoInicial;
    protected int numeroNivel;
    protected List<ObserverNivel> observadoresNivel; 
    protected List<ObserverNuevasEntidades> observerNuevasEntidades;
    protected int entidadesRestantes; //restantes para que se complete el nivel  
    protected GestorCondicionesNivel gestorCondiciones;
    //calabaza
    protected boolean permiteCalabaza;
    protected boolean calabazaAparecida;
    protected float tiempoAcumuladoCalabaza;
    protected float tiempoParaCalabaza;
    protected FabricaEntidades fabricaEntidades = FabricaEntidades.getfabricaentidades();
    //spawn fantasma
    protected float tiempoParaFantasma=40f;
    protected float tiempoAcumuladoFantasma=0f;
    protected List<float[]> posicionesFantasma; 
    protected int maxFantasmas=5;
    protected int cantFantasmas;
    
    
    public Nivel(int ancho, int alto, int cellSize, int numero){
        mapeoEntidades = new MapeoPosiciones(ancho, alto, cellSize);
        numeroNivel = numero;
        collisionManager = new ColisionManager(mapeoEntidades);
        observadoresNivel = new ArrayList<>();
        observerNuevasEntidades=new ArrayList<>();
        cantFantasmas=0;
        this.calabazaAparecida = false;
        this.tiempoAcumuladoCalabaza = 0f;
        this.tiempoParaCalabaza = 30f;

        if(numero==1 || numero==3 || numero==5) {
            permiteCalabaza=true;
        }
        else {
            permiteCalabaza = false;
        }

        posicionesFantasma= new ArrayList<>();
        posicionesFantasma.add(new float[]{ConstantesVistas.PANEL_ANCHO*0.4f,250});
        posicionesFantasma.add(new float[]{ ConstantesVistas.PANEL_ANCHO * 0.4f, 250 });
        posicionesFantasma.add(new float[]{ ConstantesVistas.PANEL_ANCHO * 0.6f, 250 });
        posicionesFantasma.add(new float[]{ ConstantesVistas.PANEL_ANCHO * 0.8f, 250 });
        posicionesFantasma.add(new float[]{ ConstantesVistas.PANEL_ANCHO * 0.5f, 150 });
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
    public void actualizar() {}

    public void actualizar(float deltaTime) {
        if(permiteCalabaza) {
            if (!calabazaAparecida) {
                tiempoAcumuladoCalabaza += deltaTime;
                
                
                if (tiempoAcumuladoCalabaza >= tiempoParaCalabaza) {
                    calabazaAparecida = true;
                    System.out.println("¡SPAWNEANDO CALABAZA!");
                    aparecerCalabaza();
                }
                return;
            }else{
                tiempoAcumuladoFantasma+=deltaTime;
                if(tiempoAcumuladoFantasma>=tiempoParaFantasma && cantFantasmas<maxFantasmas){
                    tiempoAcumuladoFantasma=0f;
                    aparecerFantasma();
                }
            }
        }
    
    }

    private void aparecerCalabaza() {
        Jugador jugador = Jugador.getInstance();
        if (jugador == null) {
            System.err.println("ERROR: Jugador es NULL, no se puede spawnear calabaza");
            return;
        }
        
        
        float[] nuevaPos = {
            (ConstantesVistas.PANEL_ANCHO / 2f),
            14
        };
        
        float x = nuevaPos[0];
        float y = nuevaPos[1];

        Calabaza calabaza = fabricaEntidades.crearCalabaza(x, y);
        
        // IMPORTANTE: Registrar en el mapeo
        calabaza.setMapeoPosiciones(mapeoEntidades);
        agregarEntidad(calabaza);
        
        // Notificar a todos los observers (esto registra en la capa gráfica)
        for(ObserverNuevasEntidades obs : observerNuevasEntidades) {
            obs.agregarEntidadNueva(calabaza);
        }
        
        System.out.println("¡Calabaza spawneada en posición: [" + nuevaPos[0] + ", " + nuevaPos[1] + "]");
    }

    private void aparecerFantasma(){
        Jugador jugador = Jugador.getInstance();
        cantFantasmas++;
        if (jugador == null) {
            System.err.println("ERROR: Jugador es NULL, no se puede spawnear calabaza");
            return;
        }

        int index=(int)(Math.random()*posicionesFantasma.size());
        float[] pos= posicionesFantasma.get(index);

        
        float x = pos[0];
        float y = pos[1];

        Fantasma fantasma = fabricaEntidades.crearFantasma(x, y);

        fantasma.setMapeoPosiciones(mapeoEntidades);
        agregarEntidad(fantasma);

        for(ObserverNuevasEntidades obs : observerNuevasEntidades) {
            obs.agregarEntidadNueva(fantasma);
        }

        System.out.println("soy un fantasma aparecido en posición: [" + pos[0] + ", " + pos[1] + "]");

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

    public void setEntidadesRestantes(int entidadesRestantes) {
        this.entidadesRestantes = entidadesRestantes;
    }

}