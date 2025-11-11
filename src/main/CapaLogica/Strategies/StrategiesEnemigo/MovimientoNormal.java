package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoNormal implements ComportamientoMovimiento {

    public void ejecutar(Enemigo enemigo) {
        float velocidad=enemigo.getVelocidadMovimiento();
        float nuevaPosX= enemigo.getPosX();
        if(enemigo.getDireccionActual()==Direccion.DERECHA){
            nuevaPosX+=velocidad;
        }else{
            nuevaPosX-=velocidad;
        }
        enemigo.setPosX(nuevaPosX);
    }
    
}
