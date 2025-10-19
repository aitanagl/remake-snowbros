package EntidadesJuego.Proyectil;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public abstract class Proyectil {
    protected int danio;
    protected float velocidad;
    protected float tiempoVida;
    protected Personaje duenio;

    protected abstract void impactarJugador(Jugador jugador);

    public abstract void impactarEnemigo(Enemigo enemigo);

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);
}
