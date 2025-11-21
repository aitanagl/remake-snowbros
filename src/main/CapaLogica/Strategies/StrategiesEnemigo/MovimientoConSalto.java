package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;

public class MovimientoConSalto implements ComportamientoMovimiento {
    protected float contadorMientrasSaltaOBaja;
    protected float contadorMientrasCamina;
    protected final float maximoEntreMovimientos = 3;
    protected boolean tocaSaltar;

    public MovimientoConSalto() {
        contadorMientrasCamina = 0;
        contadorMientrasSaltaOBaja = 0;

        tocaSaltar = true;
    }

    @Override
    public void ejecutar(Enemigo e,float deltaTime) {
        TrollAmarillo enemigo = (TrollAmarillo) e;

        int multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        enemigo.moverHorizontal(multiplicadorDireccion,deltaTime);
        
        if (enemigo.isEnSuelo() && !enemigo.isSaltando()) {
            contadorMientrasCamina += deltaTime;
            
            if (contadorMientrasCamina >= maximoEntreMovimientos) {
                if (tocaSaltar) {
                    enemigo.saltar();
                    tocaSaltar = false;
                } else {
                    enemigo.bajar();
                    tocaSaltar = true;
                }
                
                contadorMientrasCamina = 0;
            }
        }else{
            contadorMientrasCamina=0; //para que no acumule mientras cae
        }

     
    }
}