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
        // Ampliar un poco el área de búsqueda para asegurar detección
        float margen = 16f;
        
        List<EntidadJuego> entidadesCercanas = grid.obtenerEntidadesEnArea(
            e.getPosX() - margen, 
            e.getPosY() - margen, 
            e.getAncho() + (margen * 2),
            e.getAlto() + (margen * 2)
        );
        
        if(!entidadesCercanas.isEmpty()) {
            System.out.println(e.getClass().getSimpleName() + " verificando " + 
                            entidadesCercanas.size() + " entidades cercanas");
            
            for(EntidadJuego ent : entidadesCercanas) {
                if(ent != e) {
                    System.out.println("  Verificando con " + ent.getClass().getSimpleName() + 
                                    " en (" + ent.getPosX() + "," + ent.getPosY() + ")");
                    
                    if(e.getHitbox().intersects(ent.getHitbox())) {
                        System.out.println("  COLISIÓN DETECTADA con " + 
                                        ent.getClass().getSimpleName() + "!");
                        ent.colisionarCon(e);
                        e.colisionarCon(ent);
                    }
                }
            }
        } else {
            e.noHayColisiones();
        }
    }
}
