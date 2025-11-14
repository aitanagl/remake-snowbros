package CapaLogica.Estados.Jefes;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoAtaqueJefe extends EstadoJefe {

    // Manejo de plataformas
    protected Plataforma plataformaActual;
    protected float limiteIzquierdoPlataforma;
    protected float limiteDerechoPlataforma;

    private int cantidadNieveActual;
    private int tiempoCongelado;
    private static final int FRAMES_POR_FASE_DESCONGELAMIENTO = 50;
    private boolean descongelando;

    protected static final float rangoDeteccion = 250f;

    public EstadoAtaqueJefe() {
        this.plataformaActual = null;
        this.limiteIzquierdoPlataforma = 0;
        this.limiteDerechoPlataforma = 0;
    }

    @Override
    public void entrar() {
        getJefe().spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {
        // Un jefe que patrulla normalmente no salta
    }

    @Override
    public void morir() {
        getJefe().cambiarEstado(new EstadoMuriendoJefe());
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarJefe(getJefe());
    }

    @Override
    public void impactarJugador(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        // Normalmente los jefes no se congelan,
        // pero si tu juego sí lo permite, lo incluimos:
        getJefe().setCantidadNieveActual(getJefe().getCantidadNieveActual() + fuerza);

        if(getJefe().getCantidadNieveActual() >= getJefe().getResistencia()) {
            morir();
        }
    }

    @Override
    public void actualizar() {

        // gravedad simple si está en el aire
        if (!getJefe().isEnSuelo()) {
            getJefe().setPosY(getJefe().getPosY() + 2);
        }

        atacar();
    }


    private void atacar() {


        if(estaCercaDelBorde()) {
            cambiarDireccion();
        }

        getJefe().getComportamientoMovimiento().ejecutar(getJefe());

        getJefe().notificarObserverGrafico();
        getJefe().notificarObserverMovimiento();
    }

    private boolean estaCercaDelBorde() {
        if(plataformaActual == null) return false;

        float x = getJefe().getPosX();
        float ancho = getJefe().getAncho();

        return (x + ancho >= limiteDerechoPlataforma || x <= limiteIzquierdoPlataforma);
    }

    private void cambiarDireccion() {
        if (getJefe().getDireccionActual() == Direccion.DERECHA) {
            getJefe().setDireccionActual(Direccion.IZQUIERDA);
        } else {
            getJefe().setDireccionActual(Direccion.DERECHA);
        }

        getJefe().spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    private void registrarPlataforma(Plataforma p){
        if(plataformaActual != p) {
            plataformaActual = p;
            calcularLimitesPlataforma();
        }
    }

    private void calcularLimitesPlataforma(){
        if(plataformaActual != null){
            limiteDerechoPlataforma = plataformaActual.getLimiteRealDerecha();
            limiteIzquierdoPlataforma = plataformaActual.getLimiteRealIzquierda();
        }
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }


    @Override
    public void colisionarCon(Jefe otroJefe) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jugador j) {}

    @Override
    public void colisionarCon(ParedDestructible p) {}

    @Override
    public void noHayColisiones() {}
}