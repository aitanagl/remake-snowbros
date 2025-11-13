package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoConSalto implements ComportamientoMovimiento {
    int contador=0;

    @Override
    public void ejecutar(Enemigo enemigo) {
        float multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        float posSaltar=enemigo.getPosY()-enemigo.getEntornoMovimiento().getImpulsoSalto();
        contador++;
        if(contador>=120 && enemigo.isEnSuelo()){
            enemigo.getEntornoMovimiento().saltar(enemigo);
            contador=0;
        }
        float velocidad=enemigo.getVelocidadMovimiento();
        velocidad = (velocidad*multiplicadorDireccion);
        float nuevaPosX= enemigo.getPosX();
        nuevaPosX += velocidad;
        enemigo.setPosX(nuevaPosX);
        enemigo.getEntornoMovimiento().actualizarMovimiento(enemigo);
    }
}
