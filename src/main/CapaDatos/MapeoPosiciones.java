
package CapaDatos;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import Juego.EntidadJuego;
import java.util.Collection;




public class MapeoPosiciones {
    protected HashMap<Long,List<EntidadJuego>> entidades;
    protected float tamañoCelda;
    protected int anchoGrilla;
    protected int altoGrilla;
    public MapeoPosiciones(int anchoMundo, int altoMundo, float sizeCelda){
        entidades= new HashMap<Long,List<EntidadJuego>>();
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

    public void agregarEntidad(EntidadJuego e) {
    int celdaInicioX = obtenerCelda(e.getPosX());
    int celdaInicioY = obtenerCelda(e.getPosY());
    int celdaFinalX = obtenerCelda(e.getPosX() + e.getAncho());
    int celdaFinalY = obtenerCelda(e.getPosY() + e.getAlto());

    for (int i = celdaInicioX; i <= celdaFinalX; i++) {
        float posX = i * tamañoCelda;
        for (int j = celdaInicioY; j <= celdaFinalY; j++) {
            float posY = j * tamañoCelda;
            long key = hash(posX, posY);
            entidades.computeIfAbsent(key, k -> new ArrayList<>()).add(e);
            }
        }
    }

    public void eliminarEntidad(EntidadJuego e) {
    int celdaInicioX = obtenerCelda(e.getPosX());
    int celdaInicioY = obtenerCelda(e.getPosY());
    int celdaFinalX = obtenerCelda(e.getPosX() + e.getAncho());
    int celdaFinalY = obtenerCelda(e.getPosY() + e.getAlto());

    for (int i = celdaInicioX; i <= celdaFinalX; i++) {
        float posX = i * tamañoCelda;
        for (int j = celdaInicioY; j <= celdaFinalY; j++) {
            float posY = j * tamañoCelda;
            long key = hash(posX, posY);
            List<EntidadJuego> lista = entidades.get(key);
            if (lista != null) {
                lista.remove(e);
                if (lista.isEmpty()) entidades.remove(key);
                }
            }
        }
    }


    public List<EntidadJuego> obtenerEntidadesEn(float x, float y){
        return entidades.get(hash(x,y));
    }
    public List<EntidadJuego> obtenerEntidadesEnArea(float x, float y, float ancho, float alto){
        
        //celdas a iterar
        int celdaInicioX=obtenerCelda(x);
        int celdaInicioY=obtenerCelda(y);
        int celdaFinalX=obtenerCelda(x+ancho);
        int celdaFinalY=obtenerCelda(y+alto);

        //caso especia: una celda
        if (celdaInicioX == celdaFinalX && celdaInicioY == celdaFinalY) {
            List<EntidadJuego> celda = entidades.get(hash(x, y));
            return celda != null ? new ArrayList<>(celda) : new ArrayList<>();
        }

        //celdas multiples, set para evitar duplicados
        Set<EntidadJuego> resultado= new HashSet<>();

        for(int i=celdaInicioX;i<=celdaFinalX;i++){
            float posX=i*tamañoCelda;
            for(int j=celdaInicioY;j<=celdaFinalY;j++){
                List<EntidadJuego> entidadesEnCelda=entidades.get(hash(posX,j*tamañoCelda));

                if(entidadesEnCelda!=null){
                    resultado.addAll(entidadesEnCelda);
                }
            }
        }
    

        return new ArrayList<>(resultado);
    }
    public void actualizarEntidad(){
        //  TO-DO   
    }
    public void clear(){
        entidades.clear();
    }
    
    public List<EntidadJuego> obtenerTodasLasEntidades() {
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
            nuevaX,
            nuevaY,
            entidad.getAncho(),
            entidad.getAlto()
        );

        for (EntidadJuego e : posibles) {
            if (e != entidad && nuevoRect.intersects(e.getBounds())) {
                // avisar a ambas entidades si querés manejar respuesta
                entidad.colisionarCon(e);
                e.colisionarCon(entidad);
                return true;
            }
        }
        return false;
    }

}
