package CapaLogica.Strategies.StrategiesJugador;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Fabricas.FabricaEntidades;

public class DispararNormalStrategy implements DispararStrategy {
    protected FabricaEntidades fabricaentidades;

    public DispararNormalStrategy() {
        fabricaentidades = FabricaEntidades.getfabricaentidades();
    }

    public BolaDeNieve ejecutar(Jugador jugador) {
        BolaDeNieve bola = fabricaentidades.crearBolaDeNieve(jugador.getPosX(), jugador.getPosY(), jugador.getDireccionActual());
        return bola;
    }
}