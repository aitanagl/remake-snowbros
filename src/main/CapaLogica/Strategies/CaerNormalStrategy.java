package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;

public class CaerNormalStrategy implements CaerStrategy {

    public CaerNormalStrategy() {

    }

    public void ejecutar(Jugador jugador) {
        while(!jugador.isEnSuelo()) {
            float posYactual = jugador.getPosY();
            jugador.setPosY(posYactual + 1);
            jugador.notificarObserverMovimiento();
        }
        }
}