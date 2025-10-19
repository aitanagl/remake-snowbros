/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package src.entidades_juego.Estructura;

import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.Personaje.Enemigo.Enemigo;
import src.entidades_juego.PowerUp.PowerUp;
//import src.entidades_juego.Estructura.Obstaculo;

class Obstaculo extends Estructura {
    public Obstaculo(float x, float y) {
        super(x, y);
        this.destructible = true;
    }

    @Override
    public void actualizar() {
        
    }

    @Override
    public Object get_sprites() {
        return sprites;
    }

    @Override
    public int get_pos_x() {
        return get_pos_x();
    }
    @Override
    public int get_pos_y() {
        return get_pos_y();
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

    @Override
    public void colisionarCon(src.Juego.Obstaculo o) {
    }

}
