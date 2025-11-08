package EntidadesJuego.PowerUp;

import CapaLogica.ClaveSkinEntidad;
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
    protected static final int tiempoEnPantalla = 1000;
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
            System.out.println("soy un power up y me borro!");
            setActivo(false);
        }
    }

    /**
     * Verifica si el power-up sigue activo
     * Los threads se encargan de cambiar tiempoDesaparicion
     */
    public boolean isActivo() {
        activo = activo && tiempoTranscurrido < tiempoEnPantalla;
        return activo;
    }

    // Métodos de colisión con Double Dispatch (Visitor)
    // Solo implementamos los necesarios

    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Enemigo otroEnemigo) {
        // Los power-ups no colisionan significativamente con enemigos
    }

    public void colisionarCon(Proyectil proyectil) {
        // Los power-ups no son afectados por proyectiles
    }

    public void colisionarCon(PowerUp powerup) {
        // Los power-ups no colisionan entre ellos
    }

    public void colisionarCon(BolaDeNieve boladenieve) {
        // Los power-ups no son afectados por bolas de nieve
    }

    public void colisionarCon(Plataforma p) {
        // Podría usarse para física de plataformas
    }

    public void colisionarCon(Pared p) {
        // Podría usarse para física de paredes
    }

    public void colisionarCon(Jugador j) {
        this.visitarJugador(j);
        this.activo = false;
    }

    public void colisionarCon(ParedDestructible p) {
        // Los power-ups no destruyen paredes
    }

    public void noHayColisiones() {
        // Opcional: lógica cuando no hay colisiones
    }

    public float getTiempoDesaparicion() {
        return tiempoEnPantalla;
    }
}