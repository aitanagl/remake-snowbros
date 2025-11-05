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
import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Juego.EntidadJuego;
import java.awt.Rectangle;
import java.util.List;
 
public class CollisionManager {
    private static final float MARGEN_BUSQUEDA = 0f;
    private static final int EXTENSION_HITBOX_SUELO = 2;
    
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
        List<EntidadJuego> entidadesCercanas = obtenerEntidadesCercanas(mientidad);
        
        if (entidadesCercanas.isEmpty()) {
            manejarSinColisiones(mientidad);
            return;
        }
        
        boolean hayColision = procesarColisiones(mientidad, entidadesCercanas);
        
        if (!hayColision && mientidad.isEnSuelo()) {
            mientidad.noHayColisiones();
        }
    }
    
    private List<EntidadJuego> obtenerEntidadesCercanas(EntidadJuego entidad) {
        return grid.obtenerEntidadesEnArea(
            entidad.getPosX() - MARGEN_BUSQUEDA, 
            entidad.getPosY() - MARGEN_BUSQUEDA, 
            entidad.getAncho() + (MARGEN_BUSQUEDA * 2),
            entidad.getAlto() + (MARGEN_BUSQUEDA * 2)
        );
    }
    
    private boolean procesarColisiones(EntidadJuego mientidad, List<EntidadJuego> entidades) {
        boolean hayColision = false;
        Rectangle miHitbox = mientidad.getHitbox();
        
        if (miHitbox == null) {
            return false;
        }
        
        for (EntidadJuego otra : entidades) {
            if (debeIgnorarEntidad(mientidad, otra)) {
                continue;
            }
            
            if (verificarColisionDirecta(miHitbox, otra)) {
                otra.colisionarCon(mientidad);
                hayColision = true;
            } else if (mientidad.isEnSuelo()) {
                hayColision |= verificarColisionConSuelo(miHitbox, otra, mientidad);
            }
        }
        
        return hayColision;
    }
    
    private boolean debeIgnorarEntidad(EntidadJuego mientidad, EntidadJuego otra) {
        return otra == mientidad || otra.getHitbox() == null;
    }
    
    private boolean verificarColisionDirecta(Rectangle miHitbox, EntidadJuego otra) {
        return miHitbox.intersects(otra.getHitbox());
    }
    
    private boolean verificarColisionConSuelo(Rectangle miHitbox, EntidadJuego otra, 
                                               EntidadJuego mientidad) {
        Rectangle hitboxExtendida = crearHitboxExtendida(miHitbox);
        
        if (hitboxExtendida.intersects(otra.getHitbox())) {
            otra.colisionarCon(mientidad);
            return true;
        }
        
        return false;
    }
    
    private Rectangle crearHitboxExtendida(Rectangle original) {
        Rectangle extendida = (Rectangle) original.clone();
        extendida.setBounds(
            (int) extendida.getX(), 
            (int) extendida.getY() + EXTENSION_HITBOX_SUELO, 
            (int) extendida.getWidth(), 
            (int) extendida.getHeight() + EXTENSION_HITBOX_SUELO
        );
        return extendida;
    }
    
    private void manejarSinColisiones(EntidadJuego entidad) {
        if (entidad.isEnSuelo()) {
            entidad.noHayColisiones();
        }
    }
}