package EntidadesJuego.Estructura;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;

public class PlataformaMovil extends Plataforma {
    protected static final int puntos = 200;
    private static final float velocidadMovimiento = 10f;
    private boolean primeraVez;

    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        primeraVez = true;
        direccionActual = Direccion.IZQUIERDA;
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

        // Obtener límites de la plataforma ANTES de mover
        EntidadJuego primerBloque = listaPlataformaEntera.get(0);
        EntidadJuego ultimoBloque = listaPlataformaEntera.get(listaPlataformaEntera.size() - 1);
        
        float posIzqActual = primerBloque.getPosX();
        float anchoTotal = getLargoReal();
        
        float nuevaIzquierda = posIzqActual + desplazamiento;
        float nuevaDerecha = nuevaIzquierda + anchoTotal;

        // Verificar colisión con bordes
        if (nuevaIzquierda < 0 || nuevaDerecha > ConstantesVistas.PANEL_ANCHO) {
            direccionActual = (direccionActual == Direccion.DERECHA)
                    ? Direccion.IZQUIERDA
                    : Direccion.DERECHA;
            return; // No mover este frame
        }

        // Mover TODOS los bloques el mismo desplazamiento
        for (EntidadJuego bloque : listaPlataformaEntera) {
            // IMPORTANTE: No actualizar si el bloque ES esta misma instancia
            if (bloque != this) {
                bloque.setPosX(bloque.getPosX() + desplazamiento);
                bloque.actualizarHitbox();
                bloque.notificarObserverGrafico();
            }
        }

        // Actualizar esta instancia (el bloque izquierdo) UNA SOLA VEZ
        this.posX += desplazamiento;
        actualizarHitbox();
        notificarObserverGrafico();
    }

    @Override
    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY - j.getAlto());
        j.setEnSuelo(true);

        float deltaTime = 0.016f;
        float desplazamiento = (direccionActual == Direccion.DERECHA)
                ? velocidadMovimiento * deltaTime
                : -velocidadMovimiento * deltaTime;

        j.setPosX(j.getPosX() + desplazamiento);
        j.actualizarHitbox();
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