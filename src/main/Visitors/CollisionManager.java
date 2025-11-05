/*package Visitors;

import CapaDatos.MapeoPosiciones;
import Juego.EntidadJuego;
import CapaLogica.ClaveSkinEntidad;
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

                        ent.colisionarCon(mientidad);
                    }
                }
            }
        }
        
        if(!colisioneConAlgo && mientidad.getEstadoEntidadActual() == ClaveSkinEntidad.CAYENDO) {
            mientidad.noHayColisiones();
        }
    }
}*/
package Visitors;

import CapaDatos.MapeoPosiciones;
import Juego.EntidadJuego;
import CapaLogica.ClaveSkinEntidad;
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

    public void checkColision(EntidadJuego mientidad) {
        float margen = 16f;
        boolean colisioneConAlgo = false;
        
        List<EntidadJuego> entidadesCercanas = grid.obtenerEntidadesEnArea(
            mientidad.getPosX() - margen, 
            mientidad.getPosY() - margen, 
            mientidad.getAncho() + (margen * 2),
            mientidad.getAlto() + (margen * 2)
        );
        
        if (!entidadesCercanas.isEmpty()) {
            System.out.println(mientidad.getClass().getSimpleName() + " verificando " + 
                            entidadesCercanas.size() + " entidades cercanas");
            
            for (EntidadJuego ent : entidadesCercanas) {
                if (ent != mientidad) {
                    System.out.println("  Verificando con " + ent.getClass().getSimpleName() + 
                                    " en (" + ent.getPosX() + "," + ent.getPosY() + ")");
                    
                    if (mientidad.getHitbox().intersects(ent.getHitbox())) {
                        System.out.println("  COLISIÓN DETECTADA con " + 
                                        ent.getClass().getSimpleName() + "!");
                        
                        colisioneConAlgo = true;
                        ent.colisionarCon(mientidad);
                    }
                }
            }
        }
        
        // Solo marcar como "no hay colisiones" si realmente no hay
        if (!colisioneConAlgo && 
            mientidad.getEstadoEntidadActual() == ClaveSkinEntidad.CAYENDO) {
            mientidad.noHayColisiones();
        }
    }
}
