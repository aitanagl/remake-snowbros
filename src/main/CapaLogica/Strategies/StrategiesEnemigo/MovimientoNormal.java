package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoNormal implements ComportamientoMovimiento {

    @Override
    public void ejecutar(Enemigo enemigo) {
        //mover a direccion actual segun velocidad
        float velocidad= enemigo.getVelocidadMovimiento();
        float dx=(enemigo.getDireccionActual()==Direccion.DERECHA) ? velocidad : -velocidad;
        enemigo.setPosX(enemigo.getPosX()+dx);
    }
    
}
