package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Proyectil.*;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Proyectil.Proyectil;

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
    
    //protected Direccion direccionActual;
    
    public Enemigo(float x, float y, int vida, float velocidad, EstadoEnemigo estado, int puntosCongelar, int umbral, int puntosMuerte) {
        this.posX = x;
        this.posY = y;
        this.vidas = vida;
        this.enSuelo = false;
        this.velocidadMovimiento = velocidad;
        this.estado = estado;
        this.puntosAlEliminar = puntosMuerte;
        this.puntosAlCongelar = puntosCongelar;
        this.umbral = umbral;
        this.cantidadNieveActual = 0;
    }
    
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    
    abstract public void aceptarImpacto(Proyectil p);
    
    abstract public void aumentarNieve();
    
    abstract public void convertirEnBola();

//Getters y setters

    public EstadoEnemigo getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnemigo estado) {
        this.estado = estado;
    }

    public int getPuntosAlCongelar() {
        return puntosAlCongelar;
    }

    public void setPuntosAlCongelar(int puntosAlCongelar) {
        this.puntosAlCongelar = puntosAlCongelar;
    }

    public int getPuntosAlEliminar() {
        return puntosAlEliminar;
    }

    public void setPuntosAlEliminar(int puntosAlEliminar) {
        this.puntosAlEliminar = puntosAlEliminar;
    }

    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }

    public void setCantidadNieveActual(int cantidadNieveActual) {
        this.cantidadNieveActual = cantidadNieveActual;
    }

    public float get_pos_y(){
        return posY; 
    }


//Metodos
    public void aumentarNieve(int fuerza) {
        cantidadNieveActual += fuerza;
        //si el jugador tomo una pocion azul, la bola de nieve aumenta mas nieve
    }
    
    /* public void convertirEnBola() {
        estado.cambiarEstado(new EstadoBolaDeNieve(), this);
    } */
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void morir() {
        //TODO
        //MUERO CUANDO ME TRANSFORMO EN ENEMIGOBOLA, O CUANDO UNA
        //ENEMIGOBOLA ME GOLPEA
    }
    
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
    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

