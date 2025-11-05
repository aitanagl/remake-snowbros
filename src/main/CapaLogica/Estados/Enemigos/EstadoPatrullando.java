package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoPatrullando extends EstadoEnemigo{

    public EstadoPatrullando() {
        
    }

    @Override
    public void entrar() {
        System.out.println("estado patrullando");
    }

    @Override
    public void salir() {
        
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
        
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
       
    }
    
}
