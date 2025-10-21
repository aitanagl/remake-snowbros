package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;

public class Kamakichi extends Jefe {

    public Kamakichi(float[] posiciones) {
        super(posiciones);
    }

    public Kamakichi(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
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

    
}
