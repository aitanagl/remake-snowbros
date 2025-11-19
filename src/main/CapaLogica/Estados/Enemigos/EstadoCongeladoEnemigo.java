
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
    private static final int FRAMES_POR_FASE_DESCONGELAMIENTO = 7000;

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
        mapeoSkins.put(1*getEnemigo().getResistencia(),ClaveSkinEntidad.BOLA1);
        mapeoSkins.put(2*getEnemigo().getResistencia(),ClaveSkinEntidad.BOLA2);
        mapeoSkins.put(3*getEnemigo().getResistencia(),ClaveSkinEntidad.CONGELADO);
        ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
        if(claveNieve!=null)
            getEnemigo().spriteAutomatico(claveNieve);
        else 
            getEnemigo().spriteAutomatico(ClaveSkinEntidad.BOLA1);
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
        p.impactarEnemigo(getEnemigo());
    }

    @Override
    public void impactarJugador(Jugador j){}

    @Override
    public void aumentarNieve(int fuerza) {
        descongelando = false;
        cantidadNieveActual=(cantidadNieveActual+fuerza);
        if(mapeoSkins.get(cantidadNieveActual)!=null) {
            ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
            getEnemigo().spriteAutomatico(claveNieve);

            Jugador jugador = Jugador.getInstance();
            System.out.println("sume 150 ptos");
            jugador.aumentarPuntaje(getEnemigo().getPuntosAlCongelar());
        }
        
        getEnemigo().setCantidadNieveActual(getEnemigo().getCantidadNieveActual()+fuerza);
        if(getEnemigo().getCantidadNieveActual()>=3){
            getEnemigo().cambiarEstado(new EstadoBolaEnemigo());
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

                    contadorDescongelamiento = 0;

                    if (cantidadNieveActual > 0) {
                        cantidadNieveActual--;    
                        if(cantidadNieveActual==0) {
                            getEnemigo().cambiarEstadoPatrullando();
                        }
                        else {
                            ClaveSkinEntidad claveNieve = mapeoSkins.get(cantidadNieveActual);
                            getEnemigo().spriteAutomatico(claveNieve);
                        }
                    }
                    else {
                        getEnemigo().cambiarEstadoPatrullando();
                    }
                }
            }
        }
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jugador j) {
        if(mapeoSkins.get(cantidadNieveActual) == ClaveSkinEntidad.CONGELADO) {
            miEnemigo.cambiarEstado(new EstadoBolaEnemigo());
        }
    }

    @Override
    public void colisionarCon(ParedDestructible p) {}

    @Override
    public void noHayColisiones() {}

}
