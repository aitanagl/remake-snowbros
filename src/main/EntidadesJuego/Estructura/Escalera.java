package EntidadesJuego.Estructura;


import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public class Escalera extends Estructura {
    protected Sprite spriteActual;

    public Escalera(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearEscalera();
         
    }

    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }

//Metodos
    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
