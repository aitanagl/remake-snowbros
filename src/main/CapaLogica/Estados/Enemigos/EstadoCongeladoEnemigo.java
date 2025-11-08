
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


public class EstadoCongeladoEnemigo extends EstadoEnemigo {
    private Map<Integer,ClaveSkinEntidad> mapeoSkins;
    private int cantidadNieveActual;
    private int tiempoCongelado;
    private static final int TIEMPO_MAX_CONGELADO = 200;
    private static final int FRAMES_POR_FASE_DESCONGELAMIENTO = 250;

    private int contadorDescongelamiento;
    private boolean descongelando;

    public EstadoCongeladoEnemigo(int cantidadNieve) {
        mapeoSkins = new HashMap<>();
        cantidadNieveActual = cantidadNieve;
        descongelando = false;
        contadorDescongelamiento = 0;   
    }

    @Override
    public void entrar() {
        System.out.println("enemigo paso a estado congelado");
        mapeoSkins.put(1*miEnemigo.getResistencia(),ClaveSkinEntidad.BOLA1);
        mapeoSkins.put(2*miEnemigo.getResistencia(),ClaveSkinEntidad.BOLA2);
        mapeoSkins.put(3*miEnemigo.getResistencia(),ClaveSkinEntidad.CONGELADO);
        ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
        miEnemigo.spriteAutomatico(claveNieve);
        tiempoCongelado = 0;
        descongelando = false;
        contadorDescongelamiento = 0;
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
        p.impactarEnemigo(miEnemigo);
    }

    @Override
    public void impactarJugador(Jugador j){}

    @Override
    public void aumentarNieve(int fuerza) {
        descongelando = false;
        cantidadNieveActual=(cantidadNieveActual+fuerza);
        if(mapeoSkins.get(cantidadNieveActual)!=null) {
            ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
            miEnemigo.spriteAutomatico(claveNieve);
            System.out.println("me estoy congelando");

            Jugador jugador = Jugador.getInstance();
            jugador.aumentarPuntaje(miEnemigo.getPuntosAlCongelar());
        }
        
        miEnemigo.setCantidadNieveActual(miEnemigo.getCantidadNieveActual()+fuerza);
        if(miEnemigo.getCantidadNieveActual()>=3){
            miEnemigo.cambiarEstado(new EstadoBolaEnemigo());
        }
        tiempoCongelado = 0; //deberia resetear el contador
        contadorDescongelamiento = 0;
    }


    @Override
    public void actualizar() {
        tiempoCongelado++;

        if(tiempoCongelado>=TIEMPO_MAX_CONGELADO){
            if(!descongelando){
                descongelando = true;
                contadorDescongelamiento=0;
            }else {
                contadorDescongelamiento++;
                if (contadorDescongelamiento >= FRAMES_POR_FASE_DESCONGELAMIENTO) {

                    contadorDescongelamiento =0;

                    if (cantidadNieveActual > 0) {
                        cantidadNieveActual--;    
                        if(cantidadNieveActual==0) {
                            miEnemigo.cambiarEstado(new EstadoPatrullandoEnemigo());
                        }
                        else {
                            ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
                            System.out.println("Descongelándose... Fase: " + cantidadNieveActual);
                            miEnemigo.spriteAutomatico(claveNieve);
                        }
                    }
                    else {
                            System.out.println("¡Completamente descongelado!");
                            miEnemigo.cambiarEstado(new EstadoPatrullandoEnemigo());
                        }
               }
            }
        }
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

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
        if(mapeoSkins.get(cantidadNieveActual) == ClaveSkinEntidad.CONGELADO) {
            miEnemigo.cambiarEstado(new EstadoBolaEnemigo());
        }
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
    }

    @Override
    public void noHayColisiones() {
    }

}
