package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

import java.util.HashMap;
import java.util.Map;

public class EstadoCongeladoEnemigo extends EstadoEnemigo {
    private Map<Integer,EnemigoClave> mapeoSkins;
    private int skinActual;
    private int umbralEntreskins;
    private int tiempoCongelado;
    private static final int TIEMPO_MAX_CONGELADO = 180;
    public EstadoCongeladoEnemigo() {
        super();
        mapeoSkins=new HashMap<>();
        mapeoSkins.put(1,EnemigoClave.BOLA1);
        mapeoSkins.put(2,EnemigoClave.BOLA2);
        mapeoSkins.put(3,EnemigoClave.BOLA3);
        mapeoSkins.put(4,EnemigoClave.BOLA4);
        skinActual=0;
        umbralEntreskins=1;
        
    }

    @Override
    public void entrar() {
        tiempoCongelado=0;
        
    }

    @Override
    public void salir() {
        
    }
    @Override
        public void actualizar() {
            tiempoCongelado++;
            if(tiempoCongelado>TIEMPO_MAX_CONGELADO){
                miEnemigo.cambiarEstado(new EstadoEnemigoPatrullando());
            }
        }
    @Override
    public void saltar() { }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(miEnemigo);
    }

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {
        skinActual=(skinActual+fuerza)/miEnemigo.getResistencia();
        miEnemigo.setClave(mapeoSkins.get(skinActual));
        miEnemigo.setCantidadNieveActual(fuerza/miEnemigo.getResistencia());
        if(miEnemigo.getCantidadNieveActual()>=miEnemigo.getUmbralEstadoEnemigo()){
            miEnemigo.cambiarEstado(new EstadoBolaEnemigo());
        }
    }

    

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(miEnemigo);
    }

    @Override
    public void colisionarCon(Enemigo otroEnemigo) {
        if(otroEnemigo.getClave()==EnemigoClave.RODANDO){
            miEnemigo.morir();
        }
    }

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Plataforma p) {
        miEnemigo.setPosY(p.getPosY() - miEnemigo.getAlto());
    }

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jugador j) {}

    @Override
    public void colisionarCon(ParedDestructible p) {}

    @Override
    public void noHayColisiones() {
        // Aplicar gravedad (sigue afectado por gravedad)
        miEnemigo.setPosY(miEnemigo.getPosY() + 2);
        miEnemigo.notificarObserverMovimiento();
    }

    @Override
    public void patrullar() {}

    @Override
    public void perseguir() {}

}
