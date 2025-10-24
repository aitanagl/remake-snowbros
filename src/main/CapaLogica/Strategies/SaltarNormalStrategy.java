package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;

public class SaltarNormalStrategy implements SaltarStrategy {
    public SaltarNormalStrategy() {

    }

    public void ejecutar(Jugador jugador) {
        if(jugador.isEnSuelo()) {
            //TODO logica/fisica de salto mas realista
            //por ahora:
            float posicionOriginalY = jugador.getPosY(); //no se si guardarla hace falta
            float posicionActualY = posicionOriginalY;
            for(int i=0 ; i<5 ; i++) {
                posicionActualY++;
                jugador.setPosY(posicionActualY);
                //y un sleep en cada iteracion, no?
                //no me deja hacer sleep aca. creo que es en Thread,
                //pero me da miedo encarar eso ahora :(
            }

            //luego cuando termina de subir, baja la misma cantida de Y's

            for(int i=0 ; i<5 ; i++) {
                posicionActualY--;
                jugador.setPosY(posicionActualY);
                //y un sleep en cada iteracion, no?
                //no me deja hacer sleep aca. creo que es en Thread,
                //pero me da miedo encarar eso ahora :(
            }
        }
    }
}