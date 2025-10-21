package EntidadesJuego.Proyectil;
import java.util.ArrayList;
import java.util.List;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public abstract class Proyectil extends EntidadJuego {
    protected int danio;
    protected float velocidad;
    protected float tiempoVida;
    protected Personaje duenio;

    protected List<ObserverGrafico> observadoresGrafico;

    public Proyectil(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    private void inicializarAtributos() {
            observadoresGrafico = new ArrayList<>();
    }

    protected abstract void impactarJugador(Jugador jugador);

    public abstract void impactarEnemigo(Enemigo enemigo);

    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    @Override
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);
}
