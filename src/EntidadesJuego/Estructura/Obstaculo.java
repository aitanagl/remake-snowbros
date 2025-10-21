package EntidadesJuego.Estructura;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;

class Obstaculo extends Estructura {
    Sprite sprite;
    public Obstaculo(float x, float y, String ruta, Sprite sprite) {
        super(x, y);
        this.destructible = true;
        this.sprite = sprite;
    }

    @Override
    public void actualizar() {
        
    }

    @Override
    public float get_pos_x() {
        return posX;
    }
    @Override
    public float get_pos_y() {
        return posY;
    }

    @Override
    public Sprite get_sprites() {
        return sprite;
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

