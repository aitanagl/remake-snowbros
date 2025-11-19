package EntidadesJuego.Estructura;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;

public class PlataformaMovil extends Plataforma {
    protected static final int puntos = 200;
    private static final float velocidadMovimiento = 10f;
    private boolean primeraVez;

    public PlataformaMovil(float[] posiciones) {
        /*En una de las ultimas versiones de hoy la plataforma movil funcionaba correctamente y en el proceso de debuggeo del codigo 
         * empezó a fallar, estuvimos hasta antes de entregar testeando los motivos por los que podria persistir el error y no
         * logramos solucionarlo de una manera que nos dejara cómodas con el resultado. No nos queda más que comentar el error.
         */
        super(posiciones);
        primeraVez = true;
        spriteActual = fabricasprites.crearPlataformaMovil();
    }

    @Override
    public void actualizar() {
        
        float deltaTime = 0.016f;

        float desplazamiento = (direccionActual == Direccion.DERECHA)
                ? velocidadMovimiento * deltaTime
                : -velocidadMovimiento * deltaTime;
        
        float nuevaIzquierda = getPosX() + desplazamiento;
        float nuevaDerecha = nuevaIzquierda + getSpriteActual().getWidth();

        if (nuevaIzquierda < 0 || nuevaDerecha > ConstantesVistas.PANEL_ANCHO) {
            direccionActual = (direccionActual == Direccion.DERECHA)
                    ? Direccion.IZQUIERDA
                    : Direccion.DERECHA;
            return;
        }
        
        setPosX(getPosX() + desplazamiento);
        actualizarHitbox();
        notificarObserverGrafico();
        notificarObserverMovimiento();
    }

    @Override
    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY - j.getAlto());
        j.setEnSuelo(true);
        j.setEnPlataformaResbaladiza(false);

        float deltaTime = 0.016f;
        float desplazamiento = (direccionActual == Direccion.DERECHA)? velocidadMovimiento * deltaTime : -velocidadMovimiento * deltaTime;

        j.setPosX(j.getPosX() + desplazamiento);
        j.actualizarHitbox();
        
        if (j.getClaveSkinActual().equals(ClaveSkinEntidad.CAYENDO)) {
            j.spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
        
        j.notificarObserverGrafico();

        if (primeraVez) {
            j.aumentarPuntaje(puntos);
            primeraVez = false;
        }

        soportaEntidades = true;
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
}