package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoConSalto implements ComportamientoMovimiento {
    int contadorSalto=0;
    int contadorBajar=0;
    boolean salte=false;

    @Override
    public void ejecutar(Enemigo enemigo) {
        int multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;

        // Saltar cada X frames si está en suelo
        if (contadorSalto >= 600 && enemigo.isEnSuelo()) {
            enemigo.getEntornoMovimiento().saltar(enemigo);
            contadorSalto = 0;
            salte=true;
        } else {
            contadorSalto++;
            
        }
        if(contadorBajar>=600 && salte){
            enemigo.getEntornoMovimiento().bajar(enemigo);
            contadorBajar=0;
            salte=false;
        }else{
            contadorBajar++;
        }
        

        // Movimiento horizontal usando EntornoMovimiento
        enemigo.getEntornoMovimiento().moverHorizontal(enemigo, multiplicadorDireccion);

        // Actualizar física vertical
        enemigo.getEntornoMovimiento().actualizarMovimiento(enemigo);
    }

}
