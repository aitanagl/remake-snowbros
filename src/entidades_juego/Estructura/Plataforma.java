package src.entidades_juego.Estructura;

import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.Personaje.Enemigo.Enemigo;
import src.entidades_juego.PowerUp.PowerUp;
import src.entidades_juego.Estructura.Plataforma;
import src.entidades_juego.Estructura.Obstaculo;

public class Plataforma extends Estructura{
    public Plataforma(float x, float y) {
        super(x,y);
        solido=true;
    }
    
    public void colisionarCon(Jugador j){

    }

    public void colisionarCon(Enemigo e){

    }

    public void colisionarCon(PowerUp p){

    }

    public void colisionarCon(Plataforma p){

    }

    public void colisionarCon(Obstaculo o){

    }

    public void colisionarCon(Proyectil p){

    }
    
    public void actualizar(){

    }
    public Object get_sprites(){
        return sprites;
    }
    public int get_pos_x(){
        return get_pos_x();
    }

    @Override
    public int get_pos_y() {
        return get_pos_y();
    }

    @Override
    public void colisionarCon(src.Juego.Obstaculo o) {
    }

}
