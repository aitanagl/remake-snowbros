package EntidadesJuego.PowerUp;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Estructura;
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
    protected static final int tiempoEnPantalla = 3000;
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
        incrementarTiempoDeVida();
    }

    /**
     * Verifica si el power-up sigue activo
     * Los threads se encargan de cambiar tiempoDesaparicion
     */
    public boolean estaActiva() {
        return activa && tiempoTranscurrido < tiempoEnPantalla;
    }

    /**
     * Verifica colisión con otra entidad
     */
    public boolean colisiona(EntidadJuego e) {
        return hitbox != null && e.getHitbox() != null && 
               hitbox.intersects(e.getHitbox());
    }

    // Métodos de colisión con Double Dispatch (Visitor)
    // Solo implementamos los necesarios

    public void colisionarCon(EntidadJuego e) {}

    public void colisionarCon(Enemigo otroEnemigo) {}

    public void colisionarCon(Proyectil proyectil) {}

    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(BolaDeNieve boladenieve) {}

    public void colisionarCon(Plataforma p) {}

    public void colisionarCon(Escalera e) {}

    public void colisionarCon(Pared p) {}

    /**
     * Este es el método más importante - Visitor Pattern
     * Cada poción implementa esto de forma diferente
     */
    public void colisionarCon(Jugador j) {
        this.visitarJugador(j);
        this.activo = false;
    }

    public void colisionarCon(ParedDestructible p) {}

    public void noHayColisiones() {}

    public float getTiempoDesaparicion() {
        return tiempoEnPantalla;
    }

    public void incrementarTiempoDeVida() {
        tiempoTranscurrido++;
        if (tiempoTranscurrido == tiempoEnPantalla) {
            activo = false;
        }
    }
}