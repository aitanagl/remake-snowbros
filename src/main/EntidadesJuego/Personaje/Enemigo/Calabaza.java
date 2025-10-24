package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;

public class Calabaza extends Enemigo {
    protected Sprite spriteActual = new Sprite("resources/Assets/Sprites/Calabaza/carabaza quieta.png");

    public Calabaza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearCalabaza();
         
    }

    public Calabaza(float[] posiciones, int umbralEstadoEnemigo, EstadoEnemigo estado, int puntosAlEliminar,
    int cantidadNieveActual, int puntosAlCongelar) {

        super(posiciones, umbralEstadoEnemigo, estado, puntosAlEliminar, cantidadNieveActual, puntosAlCongelar);
    }
    
    public Sprite getSpriteActual() {
        return this.spriteActual;
    }
//Metodos
    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    /*@Override
    public void notificarObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
    }

    @Override
    public void agregarObserver(Observer obs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }
*/
    public void convertirEnBola() {}

    @Override
    public void colisionarCon(EntidadJuego j) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
}