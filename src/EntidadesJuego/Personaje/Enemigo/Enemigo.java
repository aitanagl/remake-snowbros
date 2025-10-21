package EntidadesJuego.Personaje.Enemigo;

import java.util.ArrayList;
import java.util.List;

import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public abstract class Enemigo extends EntidadJuego {
    
    protected EstadoEnemigo estado;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    protected int puntosAlCongelar;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    
    protected List<ObserverGrafico> observadoresGrafico;
    //protected List<ObservadorMuerteEnemigo> obsMuerte;
    
    //protected Direccion direccionActual;
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    
    public Enemigo(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }
    
    protected Enemigo(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {
        super(posiciones);
        this.umbralEstadoEnemigo = umbralEstadoEnemigo;
        this.estado = estado;
        this.puntosAlEliminar = puntosAlEliminar;
        this.puntosAlCongelar = puntosAlCongelar;
        
        this.cantidadNieveActual = 0;
    }

    

//Getters y setters

    private void inicializarAtributos() {
            observadoresGrafico = new ArrayList<>();
    }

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

//Metodos
    abstract public void convertirEnBola();

    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(this);
    }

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

    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }
    
    @Override
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }

    abstract public void colisionarConEnemigo(Enemigo otroEnemigo);

    abstract public void colisionarConProyectil(Proyectil proyectil);

    public void colisionarCon(Proyectil p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    public void colisionarCon(Plataforma p) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    public void colisionarCon(PowerUp p) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    public void colisionarCon(Enemigo e) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    public void colisionarCon(Jugador j) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

