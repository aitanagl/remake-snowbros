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
    private static final int MAX_REBOTES=3;
    private int contadorRebotes;
    private static final float velocidadRodando=1f;
    private float alturaFijaY;

    public EstadoBolaDisparadaEnemigo(Direccion dir) {
        direccionRodar = dir;
        contadorRebotes=0;
    }

    @Override
    public void entrar() {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
        alturaFijaY=getEnemigo().getPosY();
        System.out.println("entre a bola rodando");
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {}

    @Override
    public void morir() {}

    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {}

   @Override
    public void actualizar() {
        float posX = getEnemigo().getPosX();
        float ancho = getEnemigo().getAncho();
        getEnemigo().setPosY(alturaFijaY);
        // --- 1️⃣ Revisar colisión con bordes ---
        if (posX <= 0) {
            direccionRodar = Direccion.DERECHA;
            contadorRebotes++;
            posX = 0; // Lo dejamos justo al borde
        } else if (posX + ancho >= ConstantesVistas.PANEL_ANCHO) {
            direccionRodar = Direccion.IZQUIERDA;
            contadorRebotes++;
            posX = ConstantesVistas.PANEL_ANCHO - ancho;
        }

        // --- 2️⃣ Si se pasó del límite de rebotes, muere ---
        if (contadorRebotes >= MAX_REBOTES) {
            getEnemigo().morir();
            return;
        }

        // --- 3️⃣ Aplicar movimiento SOLO si no está justo pegado al borde ---
        float desplazamiento = ((direccionRodar == Direccion.DERECHA) ? 1 : -1) * velocidadRodando;
        posX += desplazamiento;

        // --- 4️⃣ Actualizar posición y hitbox ---
        getEnemigo().setPosX(posX);
   

        // --- 5️⃣ Notificar observers ---
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
        //System.out.println("DEBUG EstadoBolaDisparadaEnemigo: posY=" + getEnemigo().getPosY());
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