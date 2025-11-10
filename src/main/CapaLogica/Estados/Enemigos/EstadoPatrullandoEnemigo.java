package CapaLogica.Estados.Enemigos;

import java.awt.Rectangle;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoPatrullandoEnemigo extends EstadoEnemigo{
    private Map<Integer,ClaveSkinEntidad> mapeoSkins;
    private Direccion direccion;
    private Plataforma plataformaActual;
    private static final float velocidadCaminando=1f;

    public EstadoPatrullandoEnemigo() {
        mapeoSkins = new HashMap<>();
        
        Random random = new Random();
        int valor = random.nextInt(2) + 1; // devuelve 1 o 2
        direccion = (valor == 1)? Direccion.DERECHA : Direccion.IZQUIERDA;
    }

    @Override
    public void entrar() {
        System.out.println("estado patrullando");
        getEnemigo().setPosY(getEnemigo().getPosY() + 5);
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        // si no tiene dirección, arrancamos hacia la derecha por defecto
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
        j.notificarCambioVidas();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        getEnemigo().setCantidadNieveActual(getEnemigo().getCantidadNieveActual() + fuerza/getEnemigo().getResistencia());
        if(getEnemigo().getCantidadNieveActual()>=1){
            getEnemigo().setCantidadNieveActual(1);
            getEnemigo().cambiarEstado(new EstadoCongeladoEnemigo(getEnemigo().getCantidadNieveActual()));

            Jugador jugador = Jugador.getInstance();
            jugador.aumentarPuntaje(getEnemigo().getPuntosAlCongelar());
        }
    }

    @Override
    public void actualizar() {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);

        // Si todavía no tiene plataforma, no se mueve
        if (plataformaActual == null)
            return;

        // Verificar que siga sobre la plataforma
        Rectangle rEnemigo = getEnemigo().getHitbox();
        Rectangle rPlat = plataformaActual.getHitbox();

        boolean sigueEncima =
            (rEnemigo.x + rEnemigo.width > rPlat.x) &&
            (rEnemigo.x < rPlat.x + rPlat.width) &&
            (rEnemigo.y + rEnemigo.height <= rPlat.y + 10);

        if (!sigueEncima) {
            plataformaActual = null;       // ya no está sobre la misma plataforma
            getEnemigo().setEnSuelo(false);
            return;
        }

        float xMin = rPlat.x;
        float xMax = rPlat.x + rPlat.width - getEnemigo().getAncho();
        float xCentro = getEnemigo().getPosX() + getEnemigo().getAncho() / 2f;

        // Cambiar dirección en los bordes
        if (xCentro <= xMin + 10) {
            direccion = Direccion.DERECHA;
        } else if (xCentro >= xMax - 10) {
            direccion = Direccion.IZQUIERDA;
        }

        // Aplicar desplazamiento según dirección
        float desplazamiento = (direccion == Direccion.DERECHA ? 1 : -1) * velocidadCaminando;
        getEnemigo().setPosX(getEnemigo().getPosX() + desplazamiento);
        // System.out.println("x=" + getEnemigo().getPosX() + " | dir=" + direccion + " | plat=SI");
    }



    @Override
    public void noHayColisiones() {
        
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        System.out.println("colisione con bola");
        aceptarImpacto(b);
    }

   @Override
    public void colisionarCon(Plataforma p) {
        Rectangle rEnemigo = getEnemigo().getHitbox();
        Rectangle rPlat = p.getHitbox();

        boolean tocandoPorArriba =
            (rEnemigo.y + rEnemigo.height >= rPlat.y - 5) &&
            (rEnemigo.y + rEnemigo.height <= rPlat.y + 15) &&
            (rEnemigo.x + rEnemigo.width > rPlat.x + 5) &&
            (rEnemigo.x < rPlat.x + rPlat.width - 5);

        if (tocandoPorArriba) {
            // Solo actualizar si realmente está apoyado sobre esta plataforma
            if (plataformaActual == null || plataformaActual != p)
                plataformaActual = p;
            getEnemigo().setEnSuelo(true);
        }
    }


    @Override
    public void colisionarCon(Pared p) {
        
        
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);
        j.notificarCambioVidas();
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
        direccion = (direccion == Direccion.DERECHA)? Direccion.IZQUIERDA : Direccion.DERECHA;
    }
    
}
