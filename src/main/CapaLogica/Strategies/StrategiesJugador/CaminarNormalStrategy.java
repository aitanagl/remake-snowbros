package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class CaminarNormalStrategy implements CaminarStrategy {
    protected Direccion direccion;

    public CaminarNormalStrategy(Direccion direccion) {
        this.direccion = direccion;
    }

    public void ejecutar(Jugador jugador, Direccion dir) {
        
        if(jugador.getPosX()<ConstantesVistas.PANEL_ANCHO && jugador.getPosX()>0) {
            if(jugador.getClaveJugador()!=ClaveSkinEntidad.SALTANDO && jugador.getClaveJugador()!=ClaveSkinEntidad.CAYENDO)
                jugador.spriteAutomatico(ClaveSkinEntidad.CAMINANDO);

            int multiplicadorDireccion = (dir == Direccion.IZQUIERDA) ? -1 : 1;
            float desplazamiento = multiplicadorDireccion * 3;

            float nuevaX = jugador.getPosX() + desplazamiento;

            if (nuevaX >= 0 && nuevaX + jugador.getAncho() <= ConstantesVistas.PANEL_ANCHO) {
                jugador.setPosX(nuevaX);
                jugador.notificarObserverGrafico();
                jugador.actualizarHitbox();
                jugador.notificarObserverMovimiento();
            }
        }
        else {
            int multiplicadorDireccion = (direccion==Direccion.DERECHA) ? -1 : 1;
            jugador.setPosX(jugador.getPosX() + multiplicadorDireccion);
        }
        
    }

}