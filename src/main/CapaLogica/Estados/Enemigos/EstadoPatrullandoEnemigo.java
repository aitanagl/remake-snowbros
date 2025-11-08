package CapaLogica.Estados.Enemigos;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoPatrullandoEnemigo extends EstadoEnemigo{
    private Map<Integer,ClaveSkinEntidad> mapeoSkins;

    public EstadoPatrullandoEnemigo() {
        mapeoSkins = new HashMap<>();
        
    }

    @Override
    public void entrar() {
        System.out.println("estado patrullando");
        miEnemigo.spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    @Override
    public void salir() {
        
    }

    @Override
    public void saltar() {
        //TODO
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void morir() {
        getEnemigo().cambiarEstado(new EstadoMuriendoEnemigo());
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(miEnemigo);
    }

    @Override
    public void impactarJugador(Jugador j) {
        j.perderUnaVida();
        j.notificarCambioVidas();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        miEnemigo.setCantidadNieveActual(miEnemigo.getCantidadNieveActual() + fuerza/miEnemigo.getResistencia());
        System.out.println("DEBUG: fuerza=" + fuerza + " resistencia=" + miEnemigo.getResistencia() + " nieveActual=" + miEnemigo.getCantidadNieveActual());
        if(miEnemigo.getCantidadNieveActual()>=1){
            System.out.println("me estoy congelando");
            miEnemigo.setCantidadNieveActual(1);
            miEnemigo.cambiarEstado(new EstadoCongeladoEnemigo(miEnemigo.getCantidadNieveActual()));

            Jugador jugador = Jugador.getInstance();
            jugador.aumentarPuntaje(miEnemigo.getPuntosAlCongelar());
        }
    }


  

    @Override
    public void actualizar() {
        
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
       
    }
    
}
