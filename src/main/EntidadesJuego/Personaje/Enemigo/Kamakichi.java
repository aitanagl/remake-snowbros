package EntidadesJuego.Personaje.Enemigo;

import Fabricas.Sprite;

public class Kamakichi extends Jefe {
    protected Sprite spriteActual;

    public Kamakichi(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearKamakichi();
         
    }

    public Kamakichi(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
    }

    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

    @Override
    public void convertirEnBola() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'convertirEnBola'");
    }

   
    
}
