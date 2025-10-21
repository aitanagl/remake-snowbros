package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;

public class Obstaculo extends Estructura {
    protected Sprite spriteActual = new Sprite("Assets/Sprites/Estructuras/obstaculo.png");

    public Obstaculo(float[] posiciones, String ruta) {
        super(posiciones);
        this.destructible = true;
    }

    @Override
    public Sprite getSpriteActual() {
        // TODO Auto-generated method stub
        return spriteActual;
    }

    @Override
    public void actualizar() {
        
    }

    @Override
    public void colisionarCon(Jugador j) {
    }

    @Override
    public void colisionarCon(Enemigo e) {
    }

    @Override
    public void colisionarCon(PowerUp p) {
    }

    @Override
    public void colisionarCon(Plataforma p) {
    }

    @Override
    public void colisionarCon(Obstaculo o) {
    }

    @Override
    public void colisionarCon(Proyectil p) {
    }
}

