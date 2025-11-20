package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaLimite;
import EntidadesJuego.Estructura.PlataformaMovilLimite;
import EntidadesJuego.Estructura.PlataformaQuebradizaLimite;
import EntidadesJuego.Estructura.PlataformaResbaladizaLimite;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.Fantasma;

public class MovimientoDeambular implements ComportamientoMovimiento {
    private float t = 0f;
 

    @Override
    public void ejecutar(Enemigo e,float deltaTime) {
        Fantasma f = (Fantasma) e;

        float a = f.getRadioDeambular()*2;
        float b = f.getRadioDeambular() * 0.6f;

        float centroX = f.getXCentroRadio();
        float centroY = f.getYCentroRadio();

        t += f.getVelocidadMovimiento() * deltaTime;

        float nuevaX = centroX + (float)(a * Math.cos(t));
        float nuevaY = centroY + (float)(b * Math.sin(t) * Math.cos(t));

        f.setPosX(nuevaX);
        f.setPosY(nuevaY);

        f.notificarObserverGrafico();
        f.notificarObserverMovimiento();
    }
    
    public void colisionarCon(Plataforma plataforma, Enemigo enemigo) {}

    public void colisionarCon(PlataformaLimite p, Enemigo enemigo) {}

    public void colisionarCon(PlataformaMovilLimite p, Enemigo enemigo) {}

    public void colisionarCon(PlataformaQuebradizaLimite p, Enemigo enemigo) {}

    public void colisionarCon(PlataformaResbaladizaLimite p, Enemigo enemigo) {}
}
