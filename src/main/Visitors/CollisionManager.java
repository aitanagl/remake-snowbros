package Visitors;

import CapaDatos.MapeoPosiciones;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Proyectil.BolaDeNieve;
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
            
            for(EntidadJuego ent : entidadesCercanas) {
                if(ent != mientidad) {

                    if(mientidad.getHitbox().intersects(ent.getHitbox())) {
                        if (ent.getClass().getSimpleName().equals("BolaDeNieve")) {
                            // Si la bola pertenece al jugador, ignorar la colisión
                            if (ent.getDuenio() == mientidad) {
                                continue;
                            }
                        }

                        colisioneConAlgo = true;
                        ent.colisionarCon(mientidad);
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
