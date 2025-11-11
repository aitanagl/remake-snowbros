package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoPatrullandoEnemigo extends EstadoEnemigo{


    @Override
    public void entrar() {
        System.out.println("estado patrullando");
        getEnemigo().setPosY(getEnemigo().getPosY() + 5);
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {}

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
            System.out.println("sume 150 ptos");
            jugador.aumentarPuntaje(getEnemigo().getPuntosAlCongelar());
        }
    }

    @Override
    public void actualizar() {
        if(getEnemigo().estaCercaDelBorde()){
            getEnemigo().cambiarDireccion();
        }
        getEnemigo().getComportamientoMovimiento().ejecutar(getEnemigo());
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
        getEnemigo().setBordeDetectado(false);
        
    }



    @Override
    public void noHayColisiones() {
        getEnemigo().limpiarPlataforma();
        getEnemigo().setPosY(getEnemigo().getPosY()+2);
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }

   @Override
    public void colisionarCon(Plataforma p) {
        getEnemigo().getComportamientoColision().manejarColisionPlataforma(getEnemigo(), p);
        System.out.println("¡COLISIÓN CON PLATAFORMA DETECTADA!"); 

    }


    @Override
    public void colisionarCon(Pared p) {
        getEnemigo().getComportamientoColision().manejarColisionPared(getEnemigo(), p);
        
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);
        j.notificarCambioVidas();
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        getEnemigo().getComportamientoColision().manejarColisionParedDestructible(getEnemigo(), p);
        
    }
    
}
