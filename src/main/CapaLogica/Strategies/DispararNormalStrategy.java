package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Fabricas.FabricaEntidades;

public class DispararNormalStrategy implements DispararStrategy {
    protected FabricaEntidades fabricaentidades;

    public DispararNormalStrategy() {
        fabricaentidades = FabricaEntidades.getfabricaentidades();
    }

    public BolaDeNieve ejecutar(Jugador jugador) {
        System.out.println("quiero disparar :D");
        BolaDeNieve bola = fabricaentidades.crearBolaDeNieve(jugador.getPosX(), jugador.getPosY());
        return bola;
    }
}