package Visitors;

import Juego.EntidadJuego;
import Observers.ObserverGrafico;
import CapaDatos.MapeoPosiciones;
import Interfaces.EntidadLogica;

import java.util.List;

public class CollisionManager {
    private MapeoPosiciones grid;

    public CollisionManager(int PANEL_ANCHO, int PANEL_ALTO, float tamañoCelda) {
        grid = new MapeoPosiciones(PANEL_ANCHO, PANEL_ALTO, tamañoCelda);
    }

    public void registrarEntidad(EntidadJuego e) {
        grid.agregarEntidad(e);
    }

    public void actualizarEntidad(EntidadJuego e) {
        // eliminar y volver a agregar (simple)
        grid.eliminarEntidad(e);
        grid.agregarEntidad(e);
    }

    public void verificarColisiones(EntidadJuego e) {
        // buscar posibles colisiones en el área del hitbox
        List<EntidadJuego> posibles = grid.obtenerEntidadesEnArea(
            e.getPosX(), e.getPosY(), e.getAncho(), e.getAlto()
        );

        for (EntidadJuego otra : posibles) {
            if (otra == e) continue; //consultar si se puede usar
            if (e.getHitbox().intersects(otra.getHitbox())) {
                manejarColision(e, otra);
            }
        }
    }

    public void checkColision(EntidadJuego e) {
        e.actualizarHitbox();
        List<EntidadJuego> entidadesCercanas = grid.obtenerEntidadesEnArea(e.getPosX(), e.getPosY(), e.getSpriteActual().getWidth(), e.getSpriteActual().getHeight());
        
        if(!entidadesCercanas.isEmpty()) {
            for(EntidadJuego ent : entidadesCercanas) {
                if(ent!=e) {
                    if(e.getHitbox().intersects(ent.getHitbox())) {
                        System.out.println("colisione!");
                        ent.colisionarCon(e);
                    }
                }
            }
        }
        else {
            e.noHayColisiones();
        }
    }

    private void manejarColision(EntidadJuego e, EntidadJuego otra) {
        otra.colisionarCon(e);
    }
}
