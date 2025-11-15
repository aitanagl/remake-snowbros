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
        if (listaPlataformaEntera == null || listaPlataformaEntera.size() < 2) {
            System.err.println("PlataformaMovil: lista incompleta, tamaño = " + 
                (listaPlataformaEntera != null ? listaPlataformaEntera.size() : "null"));
            return;
        }

        float deltaTime = 0.016f;
        float desplazamiento = (direccionActual == Direccion.DERECHA)
                ? velocidadMovimiento * deltaTime
                : -velocidadMovimiento * deltaTime;

        EntidadJuego primerBloque = listaPlataformaEntera.get(0);
        EntidadJuego ultimoBloque = listaPlataformaEntera.get(listaPlataformaEntera.size() - 1);
        
        float posIzqActual = primerBloque.getPosX();
        float anchoTotal = getLargoReal();
        
        float nuevaIzquierda = posIzqActual + desplazamiento;
        float nuevaDerecha = nuevaIzquierda + anchoTotal;

        if (nuevaIzquierda < 0 || nuevaDerecha > ConstantesVistas.PANEL_ANCHO) {
            direccionActual = (direccionActual == Direccion.DERECHA)
                    ? Direccion.IZQUIERDA
                    : Direccion.DERECHA;
            return;
        }

        for (EntidadJuego bloque : listaPlataformaEntera) {
            if (bloque != this) {
                bloque.setPosX(bloque.getPosX() + desplazamiento);
                bloque.actualizarHitbox();
                bloque.notificarObserverGrafico();
            }
        }

        this.posX += desplazamiento;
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