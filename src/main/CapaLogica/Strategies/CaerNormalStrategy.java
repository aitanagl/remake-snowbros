package CapaLogica.Strategies;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Personaje.Jugador;

public class CaerNormalStrategy implements CaerStrategy {

    public CaerNormalStrategy() {

    }

    public void ejecutar(Jugador jugador) {
        while(!jugador.isEnSuelo()) {
                jugador.notificarObserverMovimiento();
                System.out.println("quiero caer");
                float posYactual = jugador.getPosY();
                jugador.setPosX(posYactual + 2);
            }
    }
}