package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.SoundManager;
import CapaLogica.Estados.Enemigos.EstadoBolaDisparadaEnemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;

public class DispararNormalStrategy implements DispararStrategy {
    protected FabricaEntidades fabricaentidades;

    public DispararNormalStrategy() {
        fabricaentidades = FabricaEntidades.getfabricaentidades();
    }

    public EntidadJuego ejecutar(Jugador jugador) {
        EntidadJuego toRet = null;
        jugador.setDisparando(true);
        if(jugador.isEmpujandoBola()) {
            jugador.setEmpujandoBola(false);
            Enemigo enemigoALanzar = jugador.getEnemigoQueEmpujo();
            if(enemigoALanzar!=null) {
                toRet = enemigoALanzar;
                enemigoALanzar.cambiarEstado(new EstadoBolaDisparadaEnemigo(jugador.getDireccionActual()));
            }
        }
        else {
            BolaDeNieve bola = fabricaentidades.crearBolaDeNieve(jugador.getPosX(), jugador.getPosY(), jugador.getDireccionActual(), jugador.getFuerza());
            SoundManager.playSound(bola.toString(), "snowshot.wav");
            toRet = bola;
        }
        return toRet;
    }
}