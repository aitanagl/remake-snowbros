package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PlataformaQuebradiza extends Plataforma {
    protected Sprite spriteActual;
    protected float tiempoHastaDesaparecer;
    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
         
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
    public void desaparecer(){
        //si paso cierto tiempo, despues de ser pisado, desaparece
        solido=false;
    }
    public void aplicarEfecto(Jugador j){
        j.setPosY(posY-j.getAlto());
        desaparecer();
        //cambiar estado jugador
    }
}
