package capa_datos;
import java.util.HashMap;
import java.util.List;

import capa_logica.entidadesJuego.EntidadJuego;


public class MapeoPosiciones {
    private HashMap<Long,List<EntidadJuego>> entidades;
    float tamañoCelda;
    int anchoGrilla;
    int altoGrilla;
    public MapeoPosiciones(int anchoMundo, int altoMundo, float sizeCelda){
        entidades= new HashMap<Long,List<EntidadJuego>>();
        tamañoCelda=sizeCelda;
        //cuantas celdas se puede dividir la pantalla segun su tamaño y tamaño de celdas asignado
        anchoGrilla=(int) Math.ceil(anchoMundo/tamañoCelda);
        altoGrilla=(int) Math.ceil(altoMundo/tamañoCelda); 
    }
    private long hash(float posx, float posy){
        int x=(int) Math.floor(posx/tamañoCelda);
        int y= (int) Math.floor(posy/tamañoCelda);

        //primos grandes para un hash mejor
        int primo1=73856093;
        int primo2=19349663;

        int hasheo=(x*primo1 + y*primo2);
        
        return hasheo & 0xffffffffL; // Evita negativos sin perder información
    }
   
    

}
