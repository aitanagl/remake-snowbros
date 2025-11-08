package EntidadesJuego.PowerUp;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public abstract class PowerUp extends EntidadJuego {
    protected static final int tiempoEnPantalla = 1500; //1.5 segundos mas o menos
    protected int tiempoTranscurrido;

    public PowerUp(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    private void inicializarAtributos() {
        tiempoTranscurrido = 0;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoPowerUp(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    public abstract void visitarJugador(Jugador jugador);

    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    public void actualizar() {
        tiempoTranscurrido++;
        if(tiempoTranscurrido >= tiempoEnPantalla){
            setActivo(false);
        }
    }

    public boolean isActivo() {
        activo = activo && tiempoTranscurrido < tiempoEnPantalla;
        return activo;
    }

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Enemigo otroEnemigo) {}

    public void colisionarCon(Proyectil proyectil) {}

    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(BolaDeNieve boladenieve) {}

    public void colisionarCon(Plataforma p) {
        this.setActivo(false);
    }

    public void colisionarCon(Escalera e) {
        this.setActivo(false);
    }

    public void colisionarCon(Pared p) {
        this.setActivo(false);
    }

    public void colisionarCon(Jugador j) {
        System.out.println(">>> COLISION detectada con " + this.getClass().getSimpleName() + 
                        " activo=" + activo + 
                        " en pos=" + getPosX() + "," + getPosY());
        if (!activo) return;

        this.visitarJugador(j);
        System.out.println(">>> PowerUp DESACTIVADO: " + this.getClass().getSimpleName());
    }


    public void colisionarCon(ParedDestructible p) {
        this.setActivo(false);
    }

    public void noHayColisiones() {}

    public float getTiempoDesaparicion() {
        return tiempoEnPantalla;
    }
}