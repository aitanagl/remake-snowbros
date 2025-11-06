package CapaLogica.Estados.Enemigos;

import java.awt.image.DirectColorModel;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoBolaDisparadaEnemigo extends EstadoEnemigo {
    protected Direccion direccionRodar;
    private static final int MAX_REBOTES=3;
    private int contadorRebotes;
    private static final float velocidadRodando=8f;

    public EstadoBolaDisparadaEnemigo(Direccion dir) {
        direccionRodar = dir;
        contadorRebotes=0;
    }

    @Override
    public void entrar() {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
        System.out.println("entre a bola rodando");
    }

    @Override
    public void salir() {
    }

    @Override
    public void saltar() {
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
    }

    @Override
    public void impactarJugador(Jugador j) {
    }

    @Override
    public void aumentarNieve(int fuerza) {
    }

    @Override
    public void actualizar() {
        //System.out.println("mover bola rodando");
        float desplazamiento = velocidadRodando;
        if(direccionRodar == Direccion.IZQUIERDA)
            desplazamiento = (desplazamiento*(-1));

        float nuevaPosX = getEnemigo().getPosX() + desplazamiento;
        getEnemigo().setPosX(nuevaPosX);
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        otroEnemigo.morir();
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
    }

    @Override
    public void colisionarCon(Plataforma p) {
    }

    @Override
    public void colisionarCon(Pared p) {
        contadorRebotes++;
        if(contadorRebotes==MAX_REBOTES) {
            getEnemigo().morir();
        }
        else {
            if(direccionRodar==Direccion.DERECHA)
                direccionRodar = Direccion.IZQUIERDA;
            else 
                direccionRodar = Direccion.DERECHA;
        }
    }

    @Override
    public void colisionarCon(Jugador j) {
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        //romper la pared?
    }

    @Override
    public void noHayColisiones() {
        //caer?
    }
    
}
