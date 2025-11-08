package CapaLogica.Estados.Enemigos;


import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;

public class EstadoBolaDisparadaEnemigo extends EstadoEnemigo {
    protected Direccion direccionRodar;
    private volatile boolean derritiendose;
    private static final int MAX_REBOTES=3;
    private static final int DURACION_DERRETIR=40;
    private int contadorRebotes, contadorFrames;
    private static final float velocidadRodando=1f;
    private float velocidadBola;
    private float alturaFijaY;

    public EstadoBolaDisparadaEnemigo(Direccion dir) {
        direccionRodar = dir;
        contadorRebotes=0;
    }

    @Override
    public void entrar() {
        contadorFrames = 0;
        derritiendose = false;
        setVelocidad(velocidadRodando);
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
        alturaFijaY=getEnemigo().getPosY();
        System.out.println("entre a bola rodando");
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {}

    @Override
    public void morir() {
        setVelocidad(0);
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLACHOCA);
        derritiendose = true;
    }

    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {}

    public float getVelocidad() {
        return velocidadBola;
    }

    public void setVelocidad(float valor) {
        velocidadBola = valor;
    }

   @Override
    public void actualizar() {
        if(derritiendose) {
            System.out.println("derritiendose("+derritiendose+")");
            contadorFrames++;
            if(contadorFrames>=DURACION_DERRETIR) {
                getEnemigo().setActivo(false);
            }
        }
        else {
            if (contadorRebotes >= MAX_REBOTES) {
                morir();
            }
            else {
                System.out.println("derritiendose("+derritiendose+")");
                float posX = getEnemigo().getPosX();
                float ancho = getEnemigo().getAncho();
                getEnemigo().setPosY(alturaFijaY);
                
                if (posX <= 0) {
                    direccionRodar = Direccion.DERECHA;
                    contadorRebotes++;
                    posX = 0;
                } else if (posX + ancho >= ConstantesVistas.PANEL_ANCHO) {
                    direccionRodar = Direccion.IZQUIERDA;
                    contadorRebotes++;
                    posX = ConstantesVistas.PANEL_ANCHO - ancho;
                }

                float desplazamiento = ((direccionRodar == Direccion.DERECHA) ? 1 : -1) * getVelocidad();
                posX += desplazamiento;

                getEnemigo().setPosX(posX);
        
                getEnemigo().notificarObserverGrafico();
                getEnemigo().notificarObserverMovimiento();
                //System.out.println("DEBUG EstadoBolaDisparadaEnemigo: posY=" + getEnemigo().getPosY());
            }
        }
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(getEnemigo() != otroEnemigo)
            otroEnemigo.morir();
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Pared p) {
        contadorRebotes++;
        if(contadorRebotes==MAX_REBOTES) {
            getEnemigo().morir();
        }
        else {
            direccionRodar = (direccionRodar == Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;
        }
    }

    @Override
    public void colisionarCon(Jugador j) {}

    @Override
    public void colisionarCon(ParedDestructible p) {
        p.desaparecer(); //hacer mejor ajio ajio
    }

    @Override
    public void noHayColisiones() {
        //caer?
        System.out.println("DEBUG noHayColisiones llamado en " + this.getClass().getSimpleName());
    }
    
}