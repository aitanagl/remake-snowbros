package src.entidades_juego.Personaje.Enemigo;

import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Personaje;
import src.entidades_juego.Personaje.Enemigo.EstadoEnemigo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public abstract class Enemigo extends Personaje {
    
    private static int VIDA_INICIAL;
    private static float VELOCIDAD_INICIAL;
    private static int PUNTOS_AL_DERROTAR; //deberia depender del enemigo 
    
    private EstadoEnemigo estado;
    private int puntosAlCongelar;
    private int puntosAlEliminar;
    private int cantidadNieveActual;
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    
    
    
   /*  @Override
    public void aceptarImpacto(Proyectil p) {
        estado.aceptarImpacto(p, this);
    } */
    
    public void aumentarNieve() {
        cantidadNieveActual++;
    }
    
    /* public void convertirEnBola() {
        estado.cambiarEstado(new EstadoBolaDeNieve(), this);
    } */
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }
    
   /*  public void setEstrategiaCaminar(CaminarStrategy estrategia) {
        this.estrategiaCaminar = estrategia;
    }
    
    public void actualizar(float deltaTime) {
        estado.manejarMovimiento(this);
        
        if (!enSuelo) {
            aplicarGravedad();
        }
    } */
    
    /* public void moverAutomaticamente(Jugador jugador) {
        estrategiaCaminar.ejecutar(this, jugador);
    } */
    
    private void aplicarGravedad() {
        posY -= 2; 
    }
    //depende del enemigo
    public  abstract void atacarJugador(Jugador jugador);
    
    public EstadoEnemigo getEstado() {
        return estado;
    }
    
    public int getPuntosAlCongelar() {
        return puntosAlCongelar;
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

