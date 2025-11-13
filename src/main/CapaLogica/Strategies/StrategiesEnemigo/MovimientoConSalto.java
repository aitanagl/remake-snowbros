package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoConSalto implements ComportamientoMovimiento {
    int contador=0;
    
    @Override
    public void ejecutar(Enemigo enemigo) {
        float multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        float posSaltar=enemigo.getPosY()+5;
        contador++;
        if(contador>=120 && enemigo.getEntornoMovimiento().plataformaEn(enemigo.getPosX(), posSaltar)){
            enemigo.setPosY(posSaltar); //conceptualmente mal pq se tepea 
            contador=0;
        }
        float velocidad=enemigo.getVelocidadMovimiento();
        velocidad = (velocidad*multiplicadorDireccion);
        float nuevaPosX= enemigo.getPosX();
        nuevaPosX += velocidad;
        enemigo.setPosX(nuevaPosX);
    }
 
    
}
