package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoNormal implements ComportamientoMovimiento {

    public void ejecutar(Enemigo enemigo) {
        float multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        //System.out.println("direccion enemigo: " + enemigo.getDireccionActual());

        float velocidad=enemigo.getVelocidadMovimiento();

        velocidad = (velocidad*multiplicadorDireccion);

        float nuevaPosX= enemigo.getPosX();
        //System.out.println("velocidad: " + velocidad);
        nuevaPosX += velocidad*0.016;
        //System.out.println("nueva pos x: " + nuevaPosX);

        enemigo.setPosX(nuevaPosX);
    }
    
}
