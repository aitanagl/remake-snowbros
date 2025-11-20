package CapaLogica.Strategies.StrategiesEnemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaLimite;
import EntidadesJuego.Estructura.PlataformaMovilLimite;
import EntidadesJuego.Estructura.PlataformaQuebradizaLimite;
import EntidadesJuego.Estructura.PlataformaResbaladizaLimite;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class MovimientoNormal implements ComportamientoMovimiento {

    public void ejecutar(Enemigo enemigo,float deltaTime) {
        float multiplicadorDireccion = (enemigo.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;

        float velocidad=enemigo.getVelocidadMovimiento();

        velocidad = (velocidad*multiplicadorDireccion);

        float nuevaPosX= enemigo.getPosX();
        nuevaPosX += velocidad*deltaTime;

        enemigo.setPosX(nuevaPosX);
    }
    
    public void colisionarCon(Plataforma plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
    }

    public void colisionarCon(PlataformaLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
        plataforma.cambiarDireccion(enemigo);
    }

    public void colisionarCon(PlataformaMovilLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
        plataforma.cambiarDireccion(enemigo);
    }

    public void colisionarCon(PlataformaQuebradizaLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
        plataforma.cambiarDireccion(enemigo);
    }

    public void colisionarCon(PlataformaResbaladizaLimite plataforma, Enemigo enemigo) {
        enemigo.chequearEnSuelo(plataforma);
        
        plataforma.aplicarEfecto(enemigo);
        plataforma.cambiarDireccion(enemigo);
    }
}
