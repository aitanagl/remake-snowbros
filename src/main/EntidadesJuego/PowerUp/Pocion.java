package EntidadesJuego.PowerUp;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.ClaveSkinEntidad;
import Fabricas.Sprite;

public abstract class Pocion extends PowerUp {
    protected float tiempoEfecto;
    protected Sprite spriteActual;
    protected float tiempoVidaRestante;
    protected Thread threadDesaparicion;
    protected final Object lockTiempo = new Object();
    private static final float tiempoVidaSegundos = 15.0f;

    public Pocion(float[] posiciones) {
        super(posiciones);
        this.tiempoEfecto = tiempoVidaSegundos;
        this.tiempoDesaparicion = tiempoVidaSegundos;
        this.tiempoVidaRestante = tiempoVidaSegundos;
        inicializarSprite();
        iniciarThreadDesaparicion();
    }

    /**
     * Inicia un thread que cuenta el tiempo de vida de la poción
     */
    private void iniciarThreadDesaparicion() {
        threadDesaparicion = new Thread(() -> {
            try {
                long tiempoMilisegundos = (long)(tiempoVidaRestante * 1000);
                Thread.sleep(tiempoMilisegundos);
                
                synchronized(lockTiempo) {
                    tiempoDesaparicion = 0;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        threadDesaparicion.setDaemon(true);
        threadDesaparicion.start();
    }

    @Override
    public boolean estaActiva() {
        synchronized(lockTiempo) {
            return tiempoDesaparicion > 0;
        }
    }

    protected abstract void inicializarSprite();

    public float getTiempoEfecto() {
        return tiempoEfecto;
    }

    public void setTiempoEfecto(float tiempoEfecto) {
        this.tiempoEfecto = tiempoEfecto;
    }

    @Override
    public void colisionarCon(Jugador j) {
        this.visitarJugador(j);
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }

    public void setSpriteActual(Sprite sprite) {
        this.spriteActual = sprite;
    }
}