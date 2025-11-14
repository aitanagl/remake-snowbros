package CapaLogica.Strategies.StrategiesEnemigo;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.Fantasma;

public class MovimientoDeambular implements ComportamientoMovimiento {
    private float angulo = 0f;
    private float velocidadAngular = 0.08f;

    @Override
    public void ejecutar(Enemigo e) {
        Fantasma miFantasma = (Fantasma) e;

        float radio = miFantasma.getRadioDeambular();
        float centroX = miFantasma.getXCentroRadio();
        float centroY = miFantasma.getYCentroRadio();

        // avanzar angulo suavemente
        angulo += velocidadAngular*0.016f;

        // movimiento circular
        float nuevaX = centroX + (float)(radio * Math.cos(angulo));
        float nuevaY = centroY + (float)(radio * Math.sin(angulo));

        miFantasma.setPosX(nuevaX);
        miFantasma.setPosY(nuevaY);
        miFantasma.notificarObserverGrafico();
        miFantasma.notificarObserverMovimiento();
    }
    
}
