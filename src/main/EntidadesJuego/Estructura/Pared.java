package EntidadesJuego.Estructura;

import Fabricas.Sprite;
import Juego.EntidadJuego;

public class Pared extends Estructura{
    protected Sprite spriteActual;

    public Pared(float[] posiciones){
        super(posiciones);
        spriteActual = fabricasprites.crearPared();
         
        
        solido=true;
        destructible=false;
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

//Metodos
    @Override
    public void actualizar() {
    }


    @Override
    public void colisionarCon(EntidadJuego j) {
        j.colisionarCon(this);
    }
}
