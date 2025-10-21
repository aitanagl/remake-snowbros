package EntidadesJuego.Proyectil;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;

public abstract class Proyectil extends EntidadJuego {
    protected int danio;
    protected float velocidad;
    protected float tiempoVida;
    protected Personaje duenio;

    public Proyectil(float[] posiciones) {
        super(posiciones);
    }

    protected abstract void impactarJugador(Jugador jugador);

    public abstract void impactarEnemigo(Enemigo enemigo);

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);
}
