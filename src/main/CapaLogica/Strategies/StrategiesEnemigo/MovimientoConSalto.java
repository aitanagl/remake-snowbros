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
            saltar();
            contadorSalto = 0;
            salte=true;
        } else {
            contadorSalto++;
            
        }
        if(contadorBajar>=600 && salte){
            bajar();
            contadorBajar=0;
            salte=false;
        }else{
            contadorBajar++;
        }
        

        // Movimiento horizontal usando EntornoMovimiento
        moverHorizontal(enemigo, multiplicadorDireccion);

    }
    private void saltar(){

    }
    private void bajar(){

    }
    private void moverHorizontal(Enemigo enemigo, int multiplicadorDireccion){
        
    }

}
