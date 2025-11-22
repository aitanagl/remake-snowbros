package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoPersiguiendoEnemigo extends EstadoEnemigo{
    private static final float RANGO_ATAQUE = 20f;
    protected  static final float RANGO_ABANDONO_X = 300f;
    protected static final float RANGO_ABANDONO_Y = 100f;
    protected float VELOCIDAD_PERSECUCION = 1f;
    
    @Override
    public void entrar() {
        if(Jugador.getInstance().getPosX() > getEnemigo().getPosX()){
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        } else {
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
        }
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
    }

    @Override
    public void salir() {
    }

    @Override
    public void saltar() {
    }

    @Override
    public void morir() {
        getEnemigo().cambiarEstado(new EstadoMuriendoEnemigo());
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(getEnemigo());

    }

    @Override
    public void impactarJugador(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        getEnemigo().setCantidadNieveActual(getEnemigo().getCantidadNieveActual() + fuerza/getEnemigo().getResistencia());
        if(getEnemigo().getCantidadNieveActual()>=1){
            getEnemigo().setCantidadNieveActual(1);
            getEnemigo().cambiarEstado(new EstadoCongeladoEnemigo(getEnemigo().getCantidadNieveActual()));

            Jugador jugador = Jugador.getInstance();
            System.out.println("sume 150 ptos");
            jugador.aumentarPuntaje(getEnemigo().getPuntosAlCongelar());
        }

    }

    @Override
    public void actualizar(float deltaTime) {
        if(!getEnemigo().isEnSuelo()) {
            getEnemigo().setPosY(getEnemigo().getPosY() + 8 );
        }
        
        perseguir(deltaTime);
    }

    public void perseguir(float deltaTime) {
        Jugador jugador = Jugador.getInstance();
        if (jugador == null) {
            getEnemigo().cambiarEstado(new EstadoPatrullandoEnemigo());
            return;
        }

        float jugadorX = jugador.getPosX();
        float jugadorY = jugador.getPosY();
        float enemigoX = getEnemigo().getPosX();
        float enemigoY = getEnemigo().getPosY();

        float distanciaX = Math.abs(jugadorX - enemigoX);
        float distanciaY = Math.abs(jugadorY - enemigoY);

        if (distanciaX > RANGO_ABANDONO_X || distanciaY > RANGO_ABANDONO_Y) {
            getEnemigo().cambiarEstado(new EstadoPatrullandoEnemigo());
            return;
        }

        if (distanciaX < RANGO_ATAQUE) {
            impactarJugador(jugador);
            return;
        }

        float velocidad = getEnemigo().getVelocidadMovimiento() * VELOCIDAD_PERSECUCION*getEnemigo().getDeltaLimitado(deltaTime);
        if (getEnemigo().isEnSuelo()) {
            if (jugadorX > enemigoX) {
                getEnemigo().setPosX((enemigoX + velocidad));
                getEnemigo().setDireccionActual(Direccion.DERECHA);
            } else {
                getEnemigo().setPosX((enemigoX - velocidad));
                getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
            }
            getEnemigo().notificarObserverMovimiento();
            getEnemigo().notificarObserverGrafico();
        }
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }

    @Override
    public void colisionarCon(Plataforma p) {
        getEnemigo().chequearChocandoConPlataforma(p);
        getEnemigo().chequearEnSuelo(p);

        getEnemigo().setPosY(p.getPosY() - getEnemigo().getAlto());
    }

    @Override
    public void colisionarCon(Pared p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
    }

    @Override
    public void noHayColisiones() {
        getEnemigo().setPosY(getEnemigo().getPosY()+2);
        getEnemigo().setEnSuelo(false);
        getEnemigo().notificarObserverMovimiento();
        getEnemigo().notificarObserverGrafico();
    }
    
}
