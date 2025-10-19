package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Proyectil.Proyectil;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public abstract class Enemigo extends Personaje {
    
/* deberia depender del enemigo en particular: cada uno tiene vida, velocidad y puntaje distintos
    private static int VIDA_INICIAL;
    private static float VELOCIDAD_INICIAL;
    private static int PUNTOS_AL_DERROTAR;
*/
    
    private EstadoEnemigo estado;
    private int puntosAlCongelar;
    private int puntosAlEliminar;
    private int cantidadNieveActual;
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    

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


//Metodos
    @Override
    public void aceptarImpacto(Proyectil proyectil) {
        proyectil.impactarEnemigo(this);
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

    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

