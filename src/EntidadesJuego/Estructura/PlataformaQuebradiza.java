package EntidadesJuego.Estructura;

import Fabricas.Sprite;

public class PlataformaQuebradiza extends Plataforma {
    protected Sprite spriteActual = new Sprite("Assets/Sprites/Estructuras/plataforma_quebradiza.png");

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        //TODO Auto-generated constructor stub
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
}
