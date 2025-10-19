package EntidadesJuego.Personaje.Enemigo;

import Grafica.Observer;
import Fabricas.Sprite;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.*;
import EntidadesJuego.PowerUp.*;
import CapaLogica.Direccion;
import EntidadesJuego.Proyectil.*;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Enemigo.EstadoEnemigo;

public abstract class Jefes extends Enemigo{
    Sprite sprite;
    public Jefes(float x, float y, int vidaMaxima, float velocidad, EstadoEnemigo estado, int puntosCongelar, int umbral, int puntosMuerte, Sprite sprit){
        super(x, y, vidaMaxima, velocidad, estado, puntosCongelar, umbral, puntosMuerte);
        this.sprite = sprit;
    }

    @Override
    public void atacarJugador(Jugador jugador) {
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
    }

    @Override
    public void notificarObservers() {
    }

    @Override
    public void actualizar() {
    }

    @Override
    public void agregarObserver(Observer obs) {
    }

    @Override
    public Sprite get_sprites() {
        return sprite;
    }

    @Override
    public float get_pos_x() {
        return posX;
    }

}

