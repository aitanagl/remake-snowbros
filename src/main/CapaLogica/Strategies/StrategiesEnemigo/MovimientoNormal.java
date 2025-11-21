package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoNormal implements ComportamientoMovimiento {

    public void ejecutar(Enemigo enemigo,float deltaTime) {
        float multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;

        float velocidad=enemigo.getVelocidadMovimiento();

        velocidad = (velocidad*multiplicadorDireccion);

        float nuevaPosX= enemigo.getPosX();
        nuevaPosX += velocidad*enemigo.getDeltaLimitado(deltaTime);

        float distanciaRecorridaEnEstePaso = Math.abs(nuevaPosX - enemigo.getPosX());
        enemigo.aumentarDistanciaRecorrida(distanciaRecorridaEnEstePaso);

        enemigo.setPosX(nuevaPosX);
    }
    
}
