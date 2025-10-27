package EntidadesJuego.Estructura;


import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Juego.EntidadJuego;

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
       j.colisionarCon(this);
    }
    public void colisionarCon(Jugador j){
        //completa el nivel y hace animacion que pasa a otro nivel
    }
    
}
