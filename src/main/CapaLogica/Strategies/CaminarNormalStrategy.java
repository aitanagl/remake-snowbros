package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.Direccion;

public class CaminarNormalStrategy implements CaminarStrategy {
    protected Direccion direccion;

    public CaminarNormalStrategy(Direccion direccion) {
        this.direccion = direccion;
    }

    public void ejecutar(Jugador jugador, Direccion direccion) {
        float desplazamiento;
        int multiplicadorDireccion = 1;

        if(direccion==Direccion.IZQUIERDA) {
            multiplicadorDireccion = -1;
        }

        desplazamiento = (multiplicadorDireccion * jugador.getVelocidadMovimiento());

        jugador.setPosX(jugador.getPosX() + desplazamiento);
    }

}