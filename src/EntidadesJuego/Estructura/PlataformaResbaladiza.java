package EntidadesJuego.Estructura;

import Fabricas.Sprite;

public class PlataformaResbaladiza extends Plataforma {

    protected Sprite spriteActual = new Sprite("Assets/Sprites/Estructuras/plataforma_resbaladiza.png");

    public PlataformaResbaladiza(float[] posiciones) {
        super(posiciones);
        //TODO Auto-generated constructor stub
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
}
