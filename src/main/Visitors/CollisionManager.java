package Visitors;

import CapaDatos.MapeoPosiciones;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Juego.EntidadJuego;

import java.awt.Rectangle;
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
        float margen = 0f;
        boolean colisioneConAlgo = false;
        
        List<EntidadJuego> entidadesCercanas = grid.obtenerEntidadesEnArea(
            mientidad.getPosX() - margen, 
            mientidad.getPosY() - margen, 
            mientidad.getAncho() + (margen * 2),
            mientidad.getAlto() + (margen * 2)
        );
        
        if(!entidadesCercanas.isEmpty()) {
            for(EntidadJuego ent : entidadesCercanas) {

                if(ent != mientidad && ent.getHitbox()!=null && mientidad.getHitbox()!=null) {
                    Rectangle mihitbox = mientidad.getHitbox();

                    if(mihitbox.intersects(ent.getHitbox())) {
                        ent.colisionarCon(mientidad);
                    }
                
                    else {
                        if(mientidad.isEnSuelo()) {
                            Rectangle hitboxExtendida = (Rectangle) mihitbox.clone();

                            hitboxExtendida.setBounds((int) hitboxExtendida.getX() - 2, (int) hitboxExtendida.getY() + 4, (int) hitboxExtendida.getWidth() + 4, (int) hitboxExtendida.getHeight());

                            boolean hitboxentendidacolisiona = hitboxExtendida.intersects(ent.getHitbox());

                            if(hitboxentendidacolisiona) {
                                ent.colisionarCon(mientidad);
                            }
                            if(!hitboxentendidacolisiona) {
                                mientidad.noHayColisiones();
                            }
                    }
                }

            }
        }
    }

        else {
            if(mientidad.isEnSuelo()) {
                mientidad.noHayColisiones();
            }
        }
        //no es redundante con el visitor de noHayColisiones?
        //pero eso no tiene visitor. este es el visitor.
        
    }
}
