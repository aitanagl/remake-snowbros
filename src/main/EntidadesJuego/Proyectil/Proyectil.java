package EntidadesJuego.Proyectil;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaTrampa;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;
 

public abstract class Proyectil extends EntidadJuego {
    protected int danio;
    protected float velocidad;
    protected float tiempoVida;
    protected Jugador duenio;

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
    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoProyectil(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }


    public void actualizar() {
        posX += velocidad * (direccionActual == Direccion.DERECHA ? 1 : -1);
        actualizarHitbox();
    }

    public void colisionarCon(EntidadJuego e) {}

    public void colisionarCon(Enemigo enemigo) {
        enemigo.aceptarImpacto(this);
    }

    public void colisionarCon(Proyectil proyectil) {}

    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(Plataforma p) {}

    public void colisionarCon(Escalera e) {}

    public void colisionarCon(Pared p) {
        desaparecer();
    }

    public void colisionarCon(PlataformaTrampa t){
        desaparecer();
    }

    public void colisionarCon(Jugador j) {
        System.out.println("Colisionó fuego con jugador");
        j.colisionarCon(this);
    }
    public void colisionarCon(ParedDestructible p) {
        desaparecer();
    }

    public void noHayColisiones() {}

    public void impactarJugador(Jugador j) {
        System.out.println("ImpactarJugador() ejecutado, activo antes desaparecer=" + activo);

        j.perderUnaVida();
        desaparecer();
    }
    public void desaparecer() {
        setActivo(false);
    }

    public abstract void impactarEnemigo(Enemigo enemigo);

    //public abstract void ImpactarParedDestructible(ParedDestructible pareddestructible);

    public Jugador getDuenio() {
      return duenio;
    }
}
