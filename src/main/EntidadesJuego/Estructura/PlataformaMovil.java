package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class PlataformaMovil extends Estructura {
    protected static final int puntos = 200;
    private static final float velocidadMovimiento=5f;
    private boolean primeraVez;


    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaMovil();
         
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        primeraVez = true;
    }
    @Override
    public void actualizar() {

    float desplazamiento = (direccionActual == Direccion.DERECHA)
            ? -velocidadMovimiento
            : velocidadMovimiento;

    float nuevaPosX = posX + desplazamiento*0.016f; // sin delta para probar

    float izquierda = nuevaPosX;
    float derecha = nuevaPosX + ancho;

    // Si está dentro de pantalla → mover
    if (izquierda >= 0 && derecha <= ConstantesVistas.PANEL_ANCHO) {
        posX = nuevaPosX;
    } 
    // Si toca borde → rebotar
    else {
        direccionActual = (direccionActual == Direccion.DERECHA)
                ? Direccion.IZQUIERDA
                : Direccion.DERECHA;
    }

    notificarObserverGrafico();
    notificarObserverMovimiento();
}

    @Override
    public void colisionarCon(Plataforma p) {
        if (this.posX < p.getPosX() && direccionActual == Direccion.IZQUIERDA)
            direccionActual = Direccion.DERECHA;

        else if (this.posX + ancho > p.getPosX() + p.getAncho() && direccionActual == Direccion.DERECHA)
            direccionActual = Direccion.IZQUIERDA;
    }


    public void colisionarCon(Jugador j){
        j.colisionarCon(this);
        primeraVez=false;
    }
    public void aplicarEfecto(Jugador j){

        // 1. Colocar al jugador arriba
        j.setPosY(posY - j.getAlto());

        // 2. Mover al jugador junto a la plataforma
        float desplazamiento = (direccionActual == Direccion.DERECHA)
                ? -velocidadMovimiento
                : velocidadMovimiento;

        j.setPosX(j.getPosX() + desplazamiento);

        j.actualizarHitbox();
        j.notificarObserverGrafico();

        // 3. Puntos solo la primera vez
        if(primeraVez){
            j.aumentarPuntaje(puntos);
            primeraVez = false;
        }

        soportaEntidades = true;
    }

}
