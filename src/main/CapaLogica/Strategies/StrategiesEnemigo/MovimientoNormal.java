package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoNormal implements ComportamientoMovimiento {

    public void ejecutar(Enemigo enemigo) {
        float velocidad = enemigo.getVelocidadMovimiento();
        float dx = (enemigo.getDireccionActual() == Direccion.DERECHA) ? velocidad : -velocidad;
        enemigo.setPosX(enemigo.getPosX() + dx);
    }
    
}
