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
import Grafica.ConstantesVistas;

public class EstadoBolaDisparadaEnemigo extends EstadoEnemigo {
    protected Direccion direccionRodar;
    private static final int MAX_REBOTES=3;
    private int contadorRebotes;
    private static final float velocidadRodando=1f;
    private float alturaFijaY;
    private static final float gravedad=0.8f;
    private float velocidadY;


    public EstadoBolaDisparadaEnemigo(Direccion dir) {
        direccionRodar = dir;
        contadorRebotes=0;
    }

    @Override
    public void entrar() {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLARODANDO);
        alturaFijaY=getEnemigo().getPosY();
        getEnemigo().setEnSuelo(true);
        velocidadY=0;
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
        float posY=getEnemigo().getPosY();
        float ancho = getEnemigo().getAncho();
        
        
        //rebote horizontal
        if (posX <= 0) {
            direccionRodar = Direccion.DERECHA;
            contadorRebotes++;
            posX = 0; // Lo dejamos justo al borde
        } else if (posX + ancho >= ConstantesVistas.PANEL_ANCHO) {
            direccionRodar = Direccion.IZQUIERDA;
            contadorRebotes++;
            posX = ConstantesVistas.PANEL_ANCHO - ancho;
        }

        if (contadorRebotes >= MAX_REBOTES) {
            getEnemigo().morir();
            return;
        }

        //movimiento hotizontal
        float desplazamiento = ((direccionRodar == Direccion.DERECHA) ? 1 : -1) * velocidadRodando;
        posX += desplazamiento;

        
        // Movimiento vertical
        float nuevaY = getEnemigo().getPosY() + velocidadY;
        getEnemigo().setPosY(nuevaY);

        // Aplicar gravedad solo si no está en el suelo
        if (!getEnemigo().isEnSuelo()) {
            velocidadY += gravedad;
        } else {
            velocidadY = 0;
        }

        getEnemigo().setPosX(posX);
        

        // --- 5️⃣ Notificar observers ---
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(getEnemigo() != otroEnemigo)
            otroEnemigo.morir();
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {}


    @Override
    public void colisionarCon(Plataforma p) {
        float posY = getEnemigo().getPosY();
        float alto = getEnemigo().getAlto();
        float posPlataforma = p.getPosY();

        // Si viene cayendo y toca la plataforma desde arriba
        if (velocidadY >= 0 && posY + alto >= posPlataforma && posY + alto - velocidadY <= posPlataforma) {
            getEnemigo().setPosY(posPlataforma - alto);
            getEnemigo().setEnSuelo(true);
            velocidadY = 0;
            alturaFijaY = posPlataforma - alto;
        }
    }

    


    @Override
    public void colisionarCon(Pared p) {
        velocidadY=0;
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
        if (getEnemigo().isEnSuelo()) {
            getEnemigo().setEnSuelo(false);
            System.out.println("DEBUG: bola ya no está en el suelo, empieza a caer");
        }
    }
    
}