package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaLimite;
import EntidadesJuego.Estructura.PlataformaMovilLimite;
import EntidadesJuego.Estructura.PlataformaQuebradizaLimite;
import EntidadesJuego.Estructura.PlataformaResbaladizaLimite;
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
        float deltaTime = 0.016f;

        int multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
        enemigo.moverHorizontal(multiplicadorDireccion);
        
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
        }

     
    }

    public void colisionarCon(Plataforma plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
    }

    public void colisionarCon(PlataformaLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
    }

    public void colisionarCon(PlataformaMovilLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
    }

    public void colisionarCon(PlataformaQuebradizaLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
    }

    public void colisionarCon(PlataformaResbaladizaLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
    }
}