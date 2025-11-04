package EntidadesJuego.Proyectil;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;
 

public abstract class Proyectil extends EntidadJuego {
    protected int danio;
    protected float velocidad;
    protected float tiempoVida;
    protected Personaje duenio;
    protected Direccion direccionActual;
    protected boolean activo;

    public Proyectil(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
        
    }

    private void inicializarAtributos() {
        this.tiempoVida = 5.0f; // segundos
        this.activo = true;

    }
    
    public float getX() {
        return posX;
    }

    public float getY() {
        return posY;
    }

    public boolean esActivo() {
        return activo;
    }


    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);;
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }


    public void actualizar() {
        posX += velocidad * (direccionActual == Direccion.DERECHA ? 1 : -1);
        actualizarHitbox();
    }

    public void colisionarCon(EntidadJuego e){}
    
    public void colisionarCon(Enemigo enemigo){
        enemigo.aceptarImpacto(this);
    }

    public void colisionarCon(Proyectil proyectil) {}

    public void colisionarCon(BolaDeNieve boladenieve) {}

    public void colisionarCon(PowerUp powerup){
    }

    public void colisionarCon(Plataforma p) {}

    public void colisionarCon(Pared p) {}

    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
    public void colisionarCon(ParedDestructible p){}

    public void noHayColisiones() {}

    public void impactarJugador(Jugador j){
        j.perderUnaVida();
        desaparecer();
    }
    public void desaparecer(){
        activo = false;
        if (mapeoPosiciones != null) {
            mapeoPosiciones.eliminarEntidad(this);
        }
        notificarObserverGrafico();
    }

    public abstract void impactarEnemigo(Enemigo enemigo);

    public Personaje getDuenio() {
        return duenio;
    }

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);
}
