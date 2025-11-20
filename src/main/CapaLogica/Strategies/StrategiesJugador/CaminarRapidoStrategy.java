package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class CaminarRapidoStrategy implements CaminarStrategy {
    protected Direccion direccion;

    public CaminarRapidoStrategy(Direccion direccion) {
        this.direccion = direccion;
    }

    public void ejecutar(Jugador jugador, Direccion dir) {
        
        if(jugador.getPosX()<ConstantesVistas.PANEL_ANCHO && jugador.getPosX()>0) {
            if(jugador.isChocandoConPlataforma() == null || jugador.isChocandoConPlataforma()!=dir) {
                if(jugador.getClaveJugador()!=ClaveSkinEntidad.SALTANDO && jugador.getClaveJugador()!=ClaveSkinEntidad.CAYENDO)
                    jugador.spriteAutomatico(ClaveSkinEntidad.CORRIENDO);

                int multiplicadorDireccion = (dir == Direccion.IZQUIERDA) ? -1 : 1;
                float desplazamiento = multiplicadorDireccion * jugador.getVelocidadMovimiento();

                float nuevaX = jugador.getPosX() + desplazamiento*0.016f;

                if (nuevaX >= 0 && nuevaX + jugador.getAncho() <= ConstantesVistas.PANEL_ANCHO) {
                    jugador.setPosX(nuevaX);
                }
            }
        }
        
    }

}