package CapaDatos;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import Juego.EntidadJuego;

/**
 * MapeoPosiciones thread-safe usando spatial hashing
 * Mantiene tu lógica de hash pero con sincronización
 */
public class MapeoPosiciones {
    protected HashMap<Long, List<EntidadJuego>> entidades;
    protected float tamañoCelda;
    protected int anchoGrilla;
    protected int altoGrilla;
    
    // ✅ LOCK para sincronización
    private final Object lock = new Object();
    
    public MapeoPosiciones(int anchoMundo, int altoMundo, float sizeCelda) {
        entidades = new HashMap<>();
        tamañoCelda = sizeCelda;
        anchoGrilla = (int) Math.ceil(anchoMundo / tamañoCelda);
        altoGrilla = (int) Math.ceil(altoMundo / tamañoCelda); 
    }

    private Long hash(float posx, float posy) {
        int x = (int) Math.floor(posx / tamañoCelda);
        int y = (int) Math.floor(posy / tamañoCelda);

        int primo1 = 73856093;
        int primo2 = 19349663;

        long hasheo = (long) x * primo1 + (long) y * primo2;
        
        return Long.valueOf(hasheo & 0xffffffffL);
    }

    private int obtenerCelda(float n) {
        return (int) Math.floor(n / tamañoCelda);
    }

    // ✅ AGREGAR ENTIDAD (Thread-Safe)
    public void agregarEntidad(EntidadJuego e) {
        synchronized (lock) {
            long key = hash(e.getPosX(), e.getPosY());
            entidades.computeIfAbsent(key, k -> new ArrayList<>());
            List<EntidadJuego> lista = entidades.get(key);
            if (!lista.contains(e)) {
                lista.add(e);
            }
        }
    }
    
    // ✅ ELIMINAR ENTIDAD (Thread-Safe)
    public void eliminarEntidad(EntidadJuego e) {
        synchronized (lock) {
            int celdaInicioX = obtenerCelda(e.getPosX());
            int celdaInicioY = obtenerCelda(e.getPosY());
            int celdaFinalX = obtenerCelda(e.getPosX() + e.getAncho());
            int celdaFinalY = obtenerCelda(e.getPosY() + e.getAlto());

            for (int i = celdaInicioX; i <= celdaFinalX; i++) {
                for (int j = celdaInicioY; j <= celdaFinalY; j++) {
                    float posX = i * tamañoCelda;
                    float posY = j * tamañoCelda;
                    long key = hash(posX, posY);
                    
                    List<EntidadJuego> lista = entidades.get(key);
                    if (lista != null) {
                        lista.remove(e);
                        if (lista.isEmpty()) {
                            entidades.remove(key);
                        }
                    }
                }
            }
        }
    }
    
    // ✅ LIMPIAR ENTIDAD DE TODAS LAS CELDAS (Thread-Safe)
    public void limpiarEntidad(EntidadJuego e) {
        synchronized (lock) {
            List<Long> keysAEliminar = new ArrayList<>();
            
            for (Map.Entry<Long, List<EntidadJuego>> entry : entidades.entrySet()) {
                List<EntidadJuego> lista = entry.getValue();
                lista.remove(e);
                if (lista.isEmpty()) {
                    keysAEliminar.add(entry.getKey());
                }
            }
            
            for (Long key : keysAEliminar) {
                entidades.remove(key);
            }
        }
    }

    // ✅ ACTUALIZAR ENTIDAD (Thread-Safe)
    public void actualizarEntidad(EntidadJuego e) {
        synchronized (lock) {
            limpiarEntidadSinLock(e);
            agregarEntidadSinLock(e);
        }
    }
    
    // ✅ OBTENER ENTIDADES EN POSICIÓN (Thread-Safe)
    public List<EntidadJuego> obtenerEntidadesEn(float x, float y) {
        synchronized (lock) {
            List<EntidadJuego> lista = entidades.get(hash(x, y));
            return lista != null ? new ArrayList<>(lista) : new ArrayList<>();
        }
    }
    
    // ✅ OBTENER ENTIDADES EN ÁREA (Thread-Safe)
    public List<EntidadJuego> obtenerEntidadesEnArea(float x, float y, float ancho, float alto) {
        synchronized (lock) {
            int celdaInicioX = obtenerCelda(x);
            int celdaInicioY = obtenerCelda(y);
            int celdaFinalX = obtenerCelda(x + ancho);
            int celdaFinalY = obtenerCelda(y + alto);

            // Caso especial: una celda
            if (celdaInicioX == celdaFinalX && celdaInicioY == celdaFinalY) {
                List<EntidadJuego> celda = entidades.get(hash(x, y));
                return celda != null ? new ArrayList<>(celda) : new ArrayList<>();
            }

            // Celdas múltiples
            Set<EntidadJuego> resultado = new HashSet<>();

            for (int i = celdaInicioX; i <= celdaFinalX; i++) {
                for (int j = celdaInicioY; j <= celdaFinalY; j++) {
                    float posX = i * tamañoCelda;
                    float posY = j * tamañoCelda;
                    long hashValue = hash(posX, posY);
                    
                    List<EntidadJuego> entidadesEnCelda = entidades.get(hashValue);

                    if (entidadesEnCelda != null) {
                        resultado.addAll(entidadesEnCelda);
                    }
                }
            }

            return new ArrayList<>(resultado);
        }
    }
    
    // ✅ OBTENER TODAS LAS ENTIDADES (Thread-Safe)
    public List<EntidadJuego> obtenerTodasLasEntidades() {
        synchronized (lock) {
            List<EntidadJuego> resultado = new ArrayList<>();
            for (List<EntidadJuego> lista : entidades.values()) {
                // ✅ IMPORTANTE: Agregar copia de cada lista
                resultado.addAll(new ArrayList<>(lista));
            }
            return resultado;
        }
    }
    
    // ✅ VERIFICAR COLISIÓN (Thread-Safe)
    public boolean hayColision(EntidadJuego entidad, float nuevaX, float nuevaY) {
        synchronized (lock) {
            Rectangle nuevoRect = new Rectangle(
                (int) nuevaX,
                (int) nuevaY,
                (int) entidad.getAncho(),
                (int) entidad.getAlto()
            );

            // Buscamos solo entidades cercanas
            List<EntidadJuego> posibles = obtenerEntidadesEnAreaSinLock(
                nuevaX - 2, nuevaY - 2,
                entidad.getAncho() + 4, entidad.getAlto() + 4
            );

            for (EntidadJuego e : posibles) {
                if (e == entidad) continue; // Evita autocolisión
                if (nuevoRect.intersects(e.getBounds())) {
                    entidad.colisionarCon(e);
                    e.colisionarCon(entidad);
                    return true;
                }
            }
            return false;
        }
    }
    
    // ✅ LIMPIAR TODO (Thread-Safe)
    public void clear() {
        synchronized (lock) {
            entidades.clear();
        }
    }
    
    // ✅ IMPRIMIR ESTADÍSTICAS (Thread-Safe)
    public void imprimirEstadoGrid() {
        synchronized (lock) {
            System.out.println("=== ESTADO DEL GRID ===");
            Map<String, Integer> contadores = new HashMap<>();
            
            for (Map.Entry<Long, List<EntidadJuego>> entry : entidades.entrySet()) {
                for (EntidadJuego e : entry.getValue()) {
                    String tipo = e.getClass().getSimpleName();
                    contadores.put(tipo, contadores.getOrDefault(tipo, 0) + 1);
                }
            }
            
            for (Map.Entry<String, Integer> entry : contadores.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue() + " instancias");
            }
            System.out.println("Total celdas ocupadas: " + entidades.size());
        }
    }
    
    // ==================== MÉTODOS PRIVADOS SIN LOCK ====================
    // Se usan cuando ya estamos dentro de un bloque sincronizado
    
    private void agregarEntidadSinLock(EntidadJuego e) {
        long key = hash(e.getPosX(), e.getPosY());
        entidades.computeIfAbsent(key, k -> new ArrayList<>());
        List<EntidadJuego> lista = entidades.get(key);
        if (!lista.contains(e)) {
            lista.add(e);
        }
    }
    
    private void limpiarEntidadSinLock(EntidadJuego e) {
        List<Long> keysAEliminar = new ArrayList<>();
        
        for (Map.Entry<Long, List<EntidadJuego>> entry : entidades.entrySet()) {
            List<EntidadJuego> lista = entry.getValue();
            lista.remove(e);
            if (lista.isEmpty()) {
                keysAEliminar.add(entry.getKey());
            }
        }
        
        for (Long key : keysAEliminar) {
            entidades.remove(key);
        }
    }
    
    private List<EntidadJuego> obtenerEntidadesEnAreaSinLock(float x, float y, float ancho, float alto) {
        int celdaInicioX = obtenerCelda(x);
        int celdaInicioY = obtenerCelda(y);
        int celdaFinalX = obtenerCelda(x + ancho);
        int celdaFinalY = obtenerCelda(y + alto);

        if (celdaInicioX == celdaFinalX && celdaInicioY == celdaFinalY) {
            List<EntidadJuego> celda = entidades.get(hash(x, y));
            return celda != null ? new ArrayList<>(celda) : new ArrayList<>();
        }

        Set<EntidadJuego> resultado = new HashSet<>();

        for (int i = celdaInicioX; i <= celdaFinalX; i++) {
            for (int j = celdaInicioY; j <= celdaFinalY; j++) {
                float posX = i * tamañoCelda;
                float posY = j * tamañoCelda;
                long hashValue = hash(posX, posY);
                
                List<EntidadJuego> entidadesEnCelda = entidades.get(hashValue);

                if (entidadesEnCelda != null) {
                    resultado.addAll(entidadesEnCelda);
                }
            }
        }

        return new ArrayList<>(resultado);
    }
}