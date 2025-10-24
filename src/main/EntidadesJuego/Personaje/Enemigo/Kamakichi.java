package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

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

    @Override
    public void colisionarConEnemigo(Enemigo otroEnemigo) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarConEnemigo'");
    }

    @Override
    public void colisionarConProyectil(Proyectil proyectil) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarConProyectil'");
    }

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    
}
