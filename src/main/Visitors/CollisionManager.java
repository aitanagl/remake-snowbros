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
                if(ent != mientidad) {
                    Rectangle mihitbox = mientidad.getHitbox();

                    if(ent.getHitbox()!=null && mihitbox!=null) {
                        if(mihitbox.intersects(ent.getHitbox())) {
                            if (ent.getClass().getSimpleName().equals("BolaDeNieve")) {
                                // Si la bola pertenece al jugador, ignorar la colisión
                                if (ent.getDuenio() == mientidad) {
                                    continue;
                                }
                            }

                            colisioneConAlgo = true;
                            ent.colisionarCon(mientidad);
                        }
                        
                        if(!colisioneConAlgo)
                        {
                            System.out.println("colisone con algo: " + colisioneConAlgo);
                            if(mientidad.isEnSuelo()) {
                            System.out.println("no hubieron colisiones. chequeando nuevamente colision");
                            Rectangle hitboxExtendida = (Rectangle) mihitbox.clone();
                            System.out.println("hitbox normal: " + mientidad.getHitbox().toString());
                            /*System.out.println("sprite normal: Y(" + mientidad.getPosX() + ") "
                                                            + "X(" + mientidad.getPosY() + ") "
                                                            + "Width(" + mientidad.getSpriteActual().getWidth() + ") "
                                                            + "Height(" + mientidad.getSpriteActual().getHeight() + ") ");
                            */

                            hitboxExtendida.setBounds((int) hitboxExtendida.getX(), (int) hitboxExtendida.getY() + 2, (int) hitboxExtendida.getWidth(), (int) hitboxExtendida.getHeight());
                            System.out.println("hitbox extendida: " + hitboxExtendida.toString());

                            if(hitboxExtendida.intersects(ent.getHitbox())) {
                                System.err.println("hitboxextendida colisiono con " + ent.getClass().getSimpleName());
                                ent.colisionarCon(mientidad);
                            }
                            else {
                                System.out.println("hitboxextendida no colisono");
                                System.out.println("hitbox de entidad: " + ent.getHitbox().toString());
                                System.err.println("mi hitbox: " + mihitbox.toString());
                                mientidad.noHayColisiones();
                            }
                        }
                    }

                    }
                }
            }
        }

        else {
            if(mientidad.isEnSuelo()) {
            System.out.println("EntidadesCercanas is empty. mientidad is en suelo: " + mientidad.isEnSuelo() + ". llamando a nohaycolisiones");
            mientidad.noHayColisiones();
            }
        }
        //no es redundante con el visitor de noHayColisiones?
        //pero eso no tiene visitor. este es el visitor.
        
    }
}
