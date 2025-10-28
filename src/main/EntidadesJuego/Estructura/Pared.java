package EntidadesJuego.Estructura;

import CapaLogica.Estados.EstadoEntidad;
import Fabricas.Sprite;

public class Pared extends Estructura{

    public Pared(float[] posiciones){
        super(posiciones);
        spriteActual = fabricasprites.crearPared();
         
        
        solido=true;
        destructible=false;
    }
    
   
    @Override
    public void actualizar() {
        //TO-DO
    }


    


    
}
