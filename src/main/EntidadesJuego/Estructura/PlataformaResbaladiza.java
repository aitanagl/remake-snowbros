package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class PlataformaResbaladiza extends Plataforma {

    protected Sprite spriteActual;
    
    public PlataformaResbaladiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaResbaladiza();
         
    }
    
    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }
    public void aplicarEfecto(Jugador j){
        float velocidad= j.getVelocidadMovimiento();
        j.setVelocidadMovimiento(velocidad-5); //harcodeado
    }

}
