package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.Fantasma;

public class MovimientoDeambular implements ComportamientoMovimiento {
    private float t = 0f;
 

    @Override
    public void ejecutar(Enemigo e) {
        Fantasma f = (Fantasma) e;

        float a = f.getRadioDeambular()*2;     // radio horizontal
        float b = f.getRadioDeambular() * 0.6f; // radio vertical (más chico para que no se vaya muy arriba/abajo)

        float centroX = f.getXCentroRadio();
        float centroY = f.getYCentroRadio();

        // avanzar parámetro sin deltaTime (pero estable)
        t += f.getVelocidadMovimiento() * 0.016f;   // si tu loop corre aprox a 60 FPS

        // Fórmula lemniscata:
        float nuevaX = centroX + (float)(a * Math.cos(t));
        float nuevaY = centroY + (float)(b * Math.sin(t) * Math.cos(t));

        f.setPosX(nuevaX);
        f.setPosY(nuevaY);

        f.notificarObserverGrafico();
        f.notificarObserverMovimiento();
    }
    
}
