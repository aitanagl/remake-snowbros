package Visitors;

import java.awt.Rectangle;
import java.util.List;

import CapaDatos.MapeoPosiciones;
import Juego.EntidadJuego;
 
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
        
        procesarColisiones(mientidad, entidadesCercanas);
    }
    
    private List<EntidadJuego> obtenerEntidadesCercanas(EntidadJuego entidad) {
        float alturaExtra=10;
        return grid.obtenerEntidadesEnArea(
            entidad.getPosX() - MARGEN_BUSQUEDA, 
            entidad.getPosY() - MARGEN_BUSQUEDA +2, 
            entidad.getAncho() + (MARGEN_BUSQUEDA * 2),
            entidad.getAlto() + (MARGEN_BUSQUEDA * 4)+alturaExtra
        );
    }
    
 private void procesarColisiones(EntidadJuego mientidad, List<EntidadJuego> entidades) {
        boolean hayColision = false;
        boolean hayColisionPlataforma = false;
        Rectangle miHitbox = mientidad.getHitbox();
        
        if (miHitbox == null) {
            return;
        }
        
      
        
        for (EntidadJuego otra : entidades) {
            if (debeIgnorarEntidad(mientidad, otra)) {
                continue;
            }
            
            if (verificarColisionDirecta(miHitbox, otra)) {
                if (mientidad.isEntidadEnemigo()) {                }
                otra.colisionarCon(mientidad);
                hayColision = true;
                
                // Verificar si es plataforma (sin instanceof)
                if (otra.isSolido() && !otra.isEntidadEnemigo()) {
                    hayColisionPlataforma = true;
                    if (mientidad.isEntidadEnemigo()) {
                        System.out.println("  >> ES PLATAFORMA/ESTRUCTURA");
                    }
                }
            } else if (mientidad.isEnSuelo()) {
                Rectangle hitboxExtendida = crearHitboxExtendida(miHitbox);
                boolean colisionSuelo = hitboxExtendida.intersects(otra.getHitbox());
                
                // DEBUG
                if (mientidad.isEntidadEnemigo()) {
                }
                
                if (colisionSuelo) {
                    if (mientidad.isEntidadEnemigo()) {
                    }
                    otra.colisionarCon(mientidad);
                    hayColision = true;
                    
                    if (otra.isSolido() && !otra.isEntidadEnemigo()) {
                        hayColisionPlataforma = true;
                        if (mientidad.isEntidadEnemigo()) {
                            System.out.println("  >> ES PLATAFORMA/ESTRUCTURA");
                        }
                    }
                }
            }
        }
        
        // DEBUG
        if (mientidad.isEntidadEnemigo()) {
            System.out.println("\nResultado hayColision: " + hayColision);
            System.out.println("Resultado hayColisionPlataforma: " + hayColisionPlataforma);
            System.out.println("=====================================\n");
        }
        
        // Solo llamar noHayColisiones si NO hay colisión con plataforma
        if (!hayColisionPlataforma && mientidad.isEnSuelo()) {
           
            mientidad.noHayColisiones();
        }
    }

    private boolean debeIgnorarEntidad(EntidadJuego mientidad, EntidadJuego otra) {
        if (otra == null || mientidad == null) {
            return true;
        }
        if (otra == mientidad) {
            return true;
        }
        if (otra.getHitbox() == null) {
            System.err.println("[CollisionManager] ⚠️ Entidad sin hitbox: " + otra.getClass().getSimpleName());
            return true;
        }
        return false;
    }
    
    private boolean verificarColisionDirecta(Rectangle miHitbox, EntidadJuego otra) {
        return miHitbox.intersects(otra.getHitbox());
    }
    
    private boolean verificarColisionConSuelo(Rectangle miHitbox, EntidadJuego otra, EntidadJuego mientidad) {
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