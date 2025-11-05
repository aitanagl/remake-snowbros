package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public class EstadoPatrullando extends EstadoEnemigo{

    public EstadoPatrullando() {
        
    }

    @Override
    public void entrar() {
        System.out.println("estado patrullando");
    }

    @Override
    public void salir() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void saltar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(miEnemigo);
    }

    @Override
    public void impactarJugador(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        miEnemigo.setCantidadNieveActual(miEnemigo.getCantidadNieveActual() + fuerza/miEnemigo.getResistencia());
        System.out.println("DEBUG: fuerza=" + fuerza + " resistencia=" + miEnemigo.getResistencia() +
                       " nieveActual=" + miEnemigo.getCantidadNieveActual());
        if(miEnemigo.getCantidadNieveActual()==1){
            miEnemigo.cambiarEstado(new EstadoCongelado());
        }
    }


    @Override
    public void morir() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void actualizar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void noHayColisiones() {
        throw new UnsupportedOperationException("Not supported yet.");
    }


    @Override
    public void colisionarCon(EntidadJuego e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        System.out.println("colisione con bola");
        aceptarImpacto(b);
    }

    @Override
    public void colisionarCon(PowerUp powerup) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Plataforma p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Pared p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Jugador j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
