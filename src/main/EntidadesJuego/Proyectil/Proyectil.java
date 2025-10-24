package EntidadesJuego.Proyectil;
import java.util.ArrayList;
import java.util.List;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public abstract class Proyectil extends EntidadJuego {
    protected int danio;
    protected float velocidad;
    protected float tiempoVida;
    protected EntidadJuego duenio;

    public Proyectil(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    private void inicializarAtributos() {
    }

    protected abstract void impactarJugador(Jugador jugador);

    public abstract void impactarEnemigo(Enemigo enemigo);

    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
         observadoresGrafico.add(o);;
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

    public void actualizar() {
        //TODO
    }

    public void colisionarCon(EntidadJuego e) {
        //TODO
    }

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);
}
