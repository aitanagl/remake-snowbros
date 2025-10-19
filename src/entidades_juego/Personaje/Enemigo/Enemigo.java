package src.entidades_juego.Personaje.Enemigo;

import src.capa_logica.Direccion;
import src.entidades_juego.Estructura.Plataforma;
import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Personaje;
import src.entidades_juego.Personaje.Proyectil;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public abstract class Enemigo extends Personaje {
    
    protected EstadoEnemigo estado;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    protected int puntosAlCongelar;
    protected int umbral;
    //protected List<ObservadorMuerteEnemigo> obsMuerte;
    
    protected Direccion direccionActual;
    
    public Enemigo(float x, float y, int vida, float velocidad, EstadoEnemigo estado, int puntosCongelar, int umbral, int puntosMuerte, Direccion direccion) {
        this.posX = x;
        this.posY = y;
        this.vida = vida;
        this.enSuelo = false;
        this.velocidadMovimiento = velocidad;
        this.estado = estado;
        this.puntosAlEliminar = puntosMuerte;
        this.puntosAlCongelar = puntosCongelar;
        this.umbral = umbral;
        this.cantidadNieveActual = 0;
        this.direccionActual = direccion;
    }
    
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    
    abstract public void aceptarImpacto(Proyectil p);
    
    abstract public void aumentarNieve();
    
    abstract public void convertirEnBola();
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }
    
    abstract public void setDireccionActual(Direccion direccion);

    abstract public void cambiarDireccion();
    
    public void actualizar(float deltaTime) {
    }
    
    //private void aplicarGravedad() {
    //    posY += 2; 
    //}

    abstract public void colisionarConPlataforma(Plataforma plataforma);

    abstract public void colisionarConJugador(Jugador jugador);

    abstract public void colisionarConEnemigo(Enemigo otroEnemigo);

    abstract public void colisionarConProyectil(Proyectil proyectil);
    
    //depende del enemigo
    public  abstract void atacarJugador(Jugador jugador);
    
    public EstadoEnemigo getEstado() {
        return estado;
    }
    
    public int getPuntosAlEliminar() {
        return puntosAlEliminar;
    }
    
    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }
    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

