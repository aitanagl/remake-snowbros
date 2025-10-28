package EntidadesJuego.Estructura;

public class Pared extends Estructura{

    public Pared(float[] posiciones){
        super(posiciones);
        spriteActual = fabricasprites.crearPared();
         
        
        solido=true;
        destructible=false;
    }
    
   

//Metodos
    @Override
    public void actualizar() {
    }



    


    
}
