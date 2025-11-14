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
    protected HashMap<Long,List<EntidadJuego>> entidades;
    protected List<EntidadJuego> enemigos;
    protected float tamañoCelda;
    protected int anchoGrilla;
    protected int altoGrilla;

    public MapeoPosiciones(int anchoMundo, int altoMundo, float sizeCelda){
        entidades= new HashMap<Long,List<EntidadJuego>>();
        enemigos= new ArrayList<>();
        tamañoCelda=sizeCelda;
        //cuantas celdas se puede dividir la pantalla segun su tamaño y tamaño de celdas asignado
        anchoGrilla=(int) Math.ceil(anchoMundo/tamañoCelda);
        altoGrilla=(int) Math.ceil(altoMundo/tamañoCelda); 
    }

    private Long hash(float posx, float posy){
        int x=(int) Math.floor(posx/tamañoCelda);
        int y= (int) Math.floor(posy/tamañoCelda);

        //primos grandes para un hash mejor
        int primo1=73856093;
        int primo2=19349663;

        long hasheo = (long)x * primo1 + (long)y * primo2;
        
        return Long.valueOf(hasheo & 0xffffffffL); // Evita negativos sin perder información
    }

    private int obtenerCelda(float n){
        return (int) Math.floor(n/tamañoCelda);
    }

    public synchronized void agregarEntidad(EntidadJuego e){
        long key=hash(e.getPosX(),e.getPosY());
        entidades.computeIfAbsent(key, k -> new ArrayList<>());
        List<EntidadJuego> lista = entidades.get(key);
        if (!lista.contains(e)){
            lista.add(e);
        }
        if(e.isEntidadEnemigo() && !enemigos.contains(e)) {
            enemigos.add(e);
        }
    }

    public void imprimirEstadoGrid() {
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

    public synchronized void eliminarEntidad(EntidadJuego e) {
        // Buscar en todas las celdas donde podría estar la entidad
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
                
                if(e.isEntidadEnemigo() && enemigos.contains(e)) {
                    enemigos.remove(e);
                }
            }
        }
    }

    public synchronized void congelarEnemigos() {
        //TODO alguien necesita avisarme, y no se tampoco donde meter el thread que funcione como timer..
        //el thread en teoria esta dentro de pocion pero no se como actualizar lo senemigso desde ahi es raro
    }

    public synchronized void limpiarEntidad(EntidadJuego e) {
        // Eliminar la entidad de TODAS las celdas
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

    public List<EntidadJuego> obtenerEntidadesEn(float x, float y){
        return entidades.get(hash(x,y));
    }

    public List<EntidadJuego> obtenerEntidadesEnArea(float x, float y, float ancho, float alto){
        int celdaInicioX = obtenerCelda(x);
        int celdaInicioY = obtenerCelda(y);
        int celdaFinalX = obtenerCelda(x + ancho);
        int celdaFinalY = obtenerCelda(y + alto);

        // caso especial: una celda
        if (celdaInicioX == celdaFinalX && celdaInicioY == celdaFinalY) {
            List<EntidadJuego> celda = entidades.get(hash(x, y));
            return celda != null ? new ArrayList<>(celda) : new ArrayList<>();
        }

        Set<EntidadJuego> resultado = new HashSet<>();

        synchronized(entidades){//no modifico mientras recorro el mapa
            for(int i = celdaInicioX; i <= celdaFinalX; i++){
                for(int j = celdaInicioY; j <= celdaFinalY; j++){
                    float posX = i * tamañoCelda;
                    float posY = j * tamañoCelda;
                    long hashValue = hash(posX, posY);
                    
                    List<EntidadJuego> entidadesEnCelda = entidades.get(hashValue);

                    if(entidadesEnCelda != null){
                        resultado.addAll(new ArrayList<>(entidadesEnCelda));
                    }
                }
            }
        }

        return new ArrayList<>(resultado);
    }

    public void actualizarEntidad(EntidadJuego e){
        limpiarEntidad(e);
        agregarEntidad(e);
    }
    
    public void clear() {
        entidades.clear();
    }
    
    public synchronized List<EntidadJuego> obtenerTodasLasEntidades() {
        List<EntidadJuego> resultado = new ArrayList<>();
        for (List<EntidadJuego> lista : entidades.values()) {
            resultado.addAll(lista);
        }
        return resultado;
    }

    public boolean hayColision(EntidadJuego entidad, float nuevaX, float nuevaY) {
        Rectangle nuevoRect = new Rectangle(
            (int) nuevaX,
            (int) nuevaY,
            (int) entidad.getAncho(),
            (int) entidad.getAlto()
        );

        // buscamos solo entidades cercanas
        List<EntidadJuego> posibles = obtenerEntidadesEnArea(
            nuevaX - 2, nuevaY - 2,
            entidad.getAncho() + 4, entidad.getAlto() + 4
        );

        for (EntidadJuego e : posibles) {
            if (e == entidad) continue;
            if (nuevoRect.intersects(e.getBounds())) {
            entidad.colisionarCon(e);
            e.colisionarCon(entidad);
            return true;
            }
        }
        return false;
    }

    public boolean hayEnemigosActivos() {
        for (EntidadJuego e : enemigos) {
            if (e.isActivo()) {
                return true;
            }
        }
        return false;
    }

}


