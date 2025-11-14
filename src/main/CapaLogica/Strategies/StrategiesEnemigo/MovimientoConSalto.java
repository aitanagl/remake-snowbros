package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;

public class MovimientoConSalto implements ComportamientoMovimiento {
    int contadorSalto=0;
    int contadorBajar=0;
    boolean salte=false;

    @Override
    public void ejecutar(Enemigo e) {
        TrollAmarillo enemigo= (TrollAmarillo) e;
        int multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;

        // Saltar cada X frames si está en suelo
        if (contadorSalto >= 600 && enemigo.isEnSuelo()) {
            enemigo.saltar();
            contadorSalto = 0;
            contadorBajar = 0;
            salte=true;
        } else {
            contadorSalto++;
            
        }
        if(contadorBajar>=600 && salte){
            enemigo.bajar();
            contadorBajar=0;
            salte=false;
        }else{
            contadorBajar++;
        }
        
        // Movimiento horizontal usando EntornoMovimiento
        enemigo.moverHorizontal(multiplicadorDireccion);
        enemigo.aplicarFisica();
      

    }
  

}
