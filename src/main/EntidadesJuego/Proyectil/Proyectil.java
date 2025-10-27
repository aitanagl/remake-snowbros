package EntidadesJuego.Proyectil;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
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
        e.colisionarCon(this);
    }
    public void impactarJugador(Jugador j){
        j.perderUnaVida();
        desaparecer();
    }
    public void desaparecer(){
        tiempoVida=0; //alguien tiene q verificar tiempo de vida para desaparecer proyectil
    }

    public abstract void impactarEnemigo(Enemigo enemigo);

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);
}
