package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;

public class MovimientoConSalto implements ComportamientoMovimiento {
    protected float contadorMientrasSaltaOBaja;
    protected float contadorMientrasCamina;
    protected final float maximoEntreMovimientos = 10;
    protected boolean tocaSaltar;

    public MovimientoConSalto() {
        contadorMientrasCamina = 0;
        contadorMientrasSaltaOBaja = 0;

        tocaSaltar = true;
    }

    @Override
    public void ejecutar(Enemigo e) {
        TrollAmarillo enemigo = (TrollAmarillo) e;

        if(contadorMientrasCamina < maximoEntreMovimientos) {
            contadorMientrasCamina += 0.016f;
            if(!enemigo.isSaltando() && !enemigo.isCayendo()) {
                int multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
                enemigo.moverHorizontal(multiplicadorDireccion);
            }
        }
        else
            if(contadorMientrasCamina>=maximoEntreMovimientos) {

                if(tocaSaltar) {
                    tocaSaltar = false;
                    enemigo.saltar();
                }
                else {
                    tocaSaltar = true;
                    System.out.println("troll inicia caida");
                    enemigo.iniciarCaida();
                }

                contadorMientrasCamina = 0;
            }
        
        enemigo.notificarObserverGrafico();
        enemigo.notificarObserverMovimiento();
    }
}