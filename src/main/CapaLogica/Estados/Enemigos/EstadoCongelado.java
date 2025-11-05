
package CapaLogica.Estados.Enemigos;

import java.util.HashMap;
import java.util.Map;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;


public class EstadoCongelado extends EstadoEnemigo {
    private Map<Integer,ClaveSkinEntidad> mapeoSkins;
    private int skinActual;
    private int tiempoCongelado;
    private static final int TIEMPO_MAX_CONGELADO=180;
    public EstadoCongelado() {
    
        mapeoSkins=new HashMap<>();
       
        skinActual=0;

   
    }

    @Override
    public void entrar() {
        System.out.println("enemigo paso a estado congelado");
        miEnemigo.spriteAutomatico(ClaveSkinEntidad.BOLA1);
        mapeoSkins.put(1*miEnemigo.getResistencia(),ClaveSkinEntidad.BOLA1);
        mapeoSkins.put(2*miEnemigo.getResistencia(),ClaveSkinEntidad.BOLA2);
        tiempoCongelado=0;
    }

    @Override
    public void salir() {
    }

    @Override
    public void saltar() {
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(miEnemigo);
    }

    @Override
    public void impactarJugador(Jugador j){}

    @Override
    public void aumentarNieve(int fuerza) {
        skinActual=(skinActual+fuerza);
        if(skinActual==1*miEnemigo.getResistencia() || skinActual==2*miEnemigo.getResistencia()){
            miEnemigo.spriteAutomatico(mapeoSkins.get(skinActual));
        }
        
        miEnemigo.setCantidadNieveActual(miEnemigo.getCantidadNieveActual()+fuerza);
        if(miEnemigo.getCantidadNieveActual()>=2){
            miEnemigo.cambiarEstado(new EstadoBola());
        }
    }

    @Override
    public void morir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'morir'");
    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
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
        System.out.println("colisiono con bola");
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

    @Override
    public void noHayColisiones() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'noHayColisiones'");
    }

}
