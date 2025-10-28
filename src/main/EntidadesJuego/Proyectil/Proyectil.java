package EntidadesJuego.Proyectil;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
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

    public void colisionarCon(EntidadJuego e){
    }
    public void colisionarCon(Enemigo enemigo){
        enemigo.aceptarImpacto(this);
    }

    public void colisionarCon(Proyectil proyectil){
    }

    public void colisionarCon(PowerUp powerup){
        //nada
    }

    public void colisionarCon(Plataforma p) {
    }

    public void colisionarCon(Pared p) {
    }

    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
    public void colisionarCon(ParedDestructible p){
    }

    public void noHayColisiones() {}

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
