package Visitors;

import CapaDatos.MapeoPosiciones;
import CapaLogica.Estados.ClaveSkinsEntidad;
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

    public void checkColision(EntidadJuego mientidad) {
        // Ampliar un poco el área de búsqueda para asegurar detección
        float margen = 16f;
        boolean colisioneConAlgo = false;
        
        List<EntidadJuego> entidadesCercanas = grid.obtenerEntidadesEnArea(
            mientidad.getPosX() - margen, 
            mientidad.getPosY() - margen, 
            mientidad.getAncho() + (margen * 2),
            mientidad.getAlto() + (margen * 2)
        );
        
        if(!entidadesCercanas.isEmpty()) {
            System.out.println(mientidad.getClass().getSimpleName() + " verificando " + 
                            entidadesCercanas.size() + " entidades cercanas");
            
            for(EntidadJuego ent : entidadesCercanas) {
                if(ent != mientidad) {
                    System.out.println("  Verificando con " + ent.getClass().getSimpleName() + 
                                    " en (" + ent.getPosX() + "," + ent.getPosY() + ")");
                    
                    if(mientidad.getHitbox().intersects(ent.getHitbox())) {
                        System.out.println("  COLISIÓN DETECTADA con " + 
                                        ent.getClass().getSimpleName() + "!");
                                        
                        colisioneConAlgo = true;

                        mientidad.colisionarCon(ent);
                    }
                }
            }
        }
        
        /*if(!colisioneConAlgo && mientidad.getEstadoEntidadActual() == EstadoEntidad.CAYENDO) {
            mientidad.noHayColisiones();
        }*/
        //no es redundante con el visitor de noHayColisiones?
        
    }
}
