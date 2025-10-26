package EntidadesJuego.Personaje.Enemigo;

import Fabricas.Sprite;

public class Moghera extends Jefe {

    public Moghera(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearMoghera();
         
    }

    public Moghera(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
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
