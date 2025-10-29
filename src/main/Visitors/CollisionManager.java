package Visitors;

import CapaDatos.MapeoPosiciones;
import Juego.EntidadJuego;
import java.util.List;
 

public class CollisionManager {
    private MapeoPosiciones grid;

    public CollisionManager(MapeoPosiciones mapeo) {
        grid = mapeo;
    }

    public void registrarEntidad(EntidadJuego e) {
        grid.agregarEntidad(e);
    }

    public void actualizarEntidad(EntidadJuego e) {
        grid.eliminarEntidad(e);
        grid.agregarEntidad(e);
    }
/* 
    public void verificarColisiones(EntidadJuego e) {
        List<EntidadJuego> posibles = grid.obtenerEntidadesEnArea(
            e.getPosX(), e.getPosY(), e.getAncho(), e.getAlto()
        );

        for (EntidadJuego otra : posibles) {
            if (otra == e) continue;
            if (e.getHitbox().intersects(otra.getHitbox())) {
                manejarColision(e, otra);
            }
        }
    } */

    public void checkColision(EntidadJuego e) {
       // e.actualizarHitbox();
        List<EntidadJuego> entidadesCercanas = grid.obtenerEntidadesEnArea(e.getPosX(), e.getPosY(), e.getSpriteActual().getWidth(), e.getSpriteActual().getHeight());
        
        if(!entidadesCercanas.isEmpty()) {
            for(EntidadJuego ent : entidadesCercanas) {
                if(ent!=e) {
                    if(e.getHitbox().intersects(ent.getHitbox())) {
                        System.out.println("colisione!");
                        ent.colisionarCon(e);
                        e.colisionarCon(ent);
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
