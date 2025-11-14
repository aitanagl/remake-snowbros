package EntidadesJuego.PowerUp;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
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
    protected boolean recogido;

    public PowerUp(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    private void inicializarAtributos() {
        tiempoTranscurrido = 0;
        recogido = false;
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
        tiempoTranscurrido += 0.016f;
        if(tiempoTranscurrido >= tiempoEnPantalla){
            setActivo(false);
        }
    }

    public boolean isActivo() {
        activo = activo && tiempoTranscurrido < tiempoEnPantalla;
        return activo;
    }

    public void setRecogido(boolean valor) {
        recogido = valor;
    }

    public boolean isRecogido() {
        return recogido;
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(Proyectil proyectil) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Jefe j) {}

    public void colisionarCon(BolaDeNieve boladenieve) {}

    @Override
    public void colisionarCon(Plataforma p) {
        this.setActivo(false);
    }

    @Override
    public void colisionarCon(Escalera e) {
        this.setActivo(false);
    }

    @Override
    public void colisionarCon(Pared p) {
        this.setActivo(false);
    }

    @Override
    public void colisionarCon(Jugador j) {
        if (!activo) return;
        j.colisionarCon(this);
    }

    public void colisionarCon(ParedDestructible p) {
        this.setActivo(false);
    }

    @Override
    public void noHayColisiones() {}

    public float getTiempoDesaparicion() {
        return tiempoEnPantalla;
    }
}