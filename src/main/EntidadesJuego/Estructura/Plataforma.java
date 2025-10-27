package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Juego.EntidadJuego;

public class Plataforma extends Estructura{
    protected Sprite spriteActual;
    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
       

         
        
        solido=true;
        
    }

    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }
    
    public void actualizar(){

    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        j.colisionarCon(this);
    }

    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY-j.getAlto());
        //j.cambiarEstadoDeCaida
        soportaEntidades=true;
    }
}
