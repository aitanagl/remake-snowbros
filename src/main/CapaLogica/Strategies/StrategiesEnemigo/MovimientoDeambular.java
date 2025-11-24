package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.Fantasma;
import Grafica.ConstantesVistas;

public class MovimientoDeambular implements ComportamientoMovimiento {
    private float t = (float)(Math.PI/2);

    @Override
    public void ejecutar(Enemigo e, float deltaTime) {
        Fantasma f = (Fantasma) e;

        float a = f.getRadioDeambular() * 1.5f;
        float b = f.getRadioDeambular() * 0.8f;

        float centroX = f.getXCentroRadio();
        float centroY = f.getYCentroRadio();

        float velocidadAngular = f.getVelocidadMovimiento() / f.getRadioDeambular();
        t += velocidadAngular * f.getDeltaLimitado(deltaTime);

        if (t > Math.PI * 2) {
            t -= Math.PI * 2;
        }

        // Posición objetivo según la elipse
        float targetX = centroX + (float)(a * Math.cos(t));
        float targetY = centroY + (float)(b * Math.sin(t) * Math.cos(t));

        float maxDelta = 4f; // píxeles máximos por frame

        float dx = targetX - f.getPosX();
        float dy = targetY - f.getPosY();

        // si se mueve demasiado rápido, recortar
        if (Math.abs(dx) > maxDelta)
            dx = Math.signum(dx) * maxDelta;

        if (Math.abs(dy) > maxDelta)
            dy = Math.signum(dy) * maxDelta;

        float nuevaX = f.getPosX() + dx;
        float nuevaY = f.getPosY() + dy;
        // ------------------------------

        // Límites del panel
        if (nuevaX < 0) {
            nuevaX = 0;
        } else if (nuevaX + f.getAncho() > ConstantesVistas.PANEL_ANCHO) {
            nuevaX = ConstantesVistas.PANEL_ANCHO - f.getAncho();
        }

        f.setPosX(nuevaX);
        f.setPosY(nuevaY);
        f.actualizarHitbox();

        f.notificarObserverGrafico();
        f.notificarObserverMovimiento();
    }
}
