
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


public class EstadoCongelado extends EstadoEnemigo {
    private Map<Integer,ClaveSkinEntidad> mapeoSkins;
    private int cantidadNieveActual;
    private int tiempoCongelado;
    private static final int TIEMPO_MAX_CONGELADO = 180;

    public EstadoCongelado() {
        mapeoSkins=new HashMap<>();
       
        cantidadNieveActual=1;

   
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
        cantidadNieveActual=(cantidadNieveActual+fuerza);
        if(mapeoSkins.get(cantidadNieveActual)!=null) {
            ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
            miEnemigo.spriteAutomatico(claveNieve);
        }
        
        miEnemigo.setCantidadNieveActual(miEnemigo.getCantidadNieveActual()+fuerza);
        if(miEnemigo.getCantidadNieveActual()>=3){
            miEnemigo.cambiarEstado(new EstadoBola());
        }
    }


    @Override
    public void actualizar() {
        tiempoCongelado++;
        if(tiempoCongelado>=TIEMPO_MAX_CONGELADO){
            
            if(mapeoSkins.get(cantidadNieveActual)!=null) {
                ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
                miEnemigo.spriteAutomatico(claveNieve);
            }
        }
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
   
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        System.out.println("colisiono con bola");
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

    @Override
    public void noHayColisiones() {
    }

}
