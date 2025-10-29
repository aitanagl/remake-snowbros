package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

public class CaminarNormalStrategy implements CaminarStrategy {
    protected Direccion direccion;

    public CaminarNormalStrategy(Direccion direccion) {
        this.direccion = direccion;
    }

    public void ejecutar(Jugador jugador, Direccion direccion) {
        if(jugador.puedeMoverse()) {
        jugador.spriteAutomatico(EstadoEntidad.CAMINANDO);

        float desplazamiento;
        int multiplicadorDireccion = 1;

        if(direccion==Direccion.IZQUIERDA) {
            multiplicadorDireccion = -1;
        }

        //desplazamiento = (multiplicadorDireccion * jugador.getVelocidadMovimiento());
        desplazamiento = (multiplicadorDireccion * 3);

        jugador.setPosX(jugador.getPosX() + desplazamiento);
        jugador.notificarObserverMovimiento();
    }
        
    }

}