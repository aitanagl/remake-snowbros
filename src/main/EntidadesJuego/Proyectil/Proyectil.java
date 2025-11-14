package EntidadesJuego.Proyectil;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Jefe.Jefe;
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
    protected EntidadJuego duenio;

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
        observadoresGrafico.add(o);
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

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Enemigo enemigo) {
        enemigo.aceptarImpacto(this);
    }

    @Override
    public void colisionarCon(Proyectil proyectil) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Escalera e) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jefe j) {}

    public void colisionarCon(Trampa t){
        desaparecer();
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
    
    public void colisionarCon(ParedDestructible p) {}

    @Override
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

    public abstract void impactarJefe(Jefe jefe);

    public EntidadJuego getDuenio() {
      return duenio;
    }
    public void setDuenio(EntidadJuego e){
        duenio=e;
    }
}
