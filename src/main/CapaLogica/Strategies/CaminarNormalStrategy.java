package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;
import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;

public class CaminarNormalStrategy implements CaminarStrategy {
    protected Direccion direccion;

    public CaminarNormalStrategy(Direccion direccion) {
        this.direccion = direccion;
    }

    public void ejecutar(Jugador jugador, Direccion dir) {
        
        if(jugador.getPosX()<ConstantesVistas.PANEL_ANCHO && jugador.getPosX()>0) {
            if(jugador.getEstadoActual()!=ClaveSkinsEntidad.SALTANDO && jugador.getEstadoActual()!=ClaveSkinsEntidad.CAYENDO)
                jugador.spriteAutomatico(ClaveSkinsEntidad.CAMINANDO);

            int multiplicadorDireccion = (dir == Direccion.IZQUIERDA) ? -1 : 1;
            float desplazamiento = multiplicadorDireccion * 3;

            float nuevaX = jugador.getPosX() + desplazamiento;

            if (nuevaX >= 0 && nuevaX + jugador.getAncho() <= ConstantesVistas.PANEL_ANCHO) {
                jugador.setPosX(nuevaX);
                jugador.notificarObserverMovimiento();
            }
        }
        else {
            int multiplicadorDireccion = (direccion==Direccion.DERECHA) ? -1 : 1;
            jugador.setPosX(jugador.getPosX() + multiplicadorDireccion);
        }
        
    }

}