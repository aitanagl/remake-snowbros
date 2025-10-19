package EntidadesJuego.Estructura;

import java.util.List;
import Fabricas.Sprite;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.*;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.*;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.Obstaculo;

public class Plataforma extends Estructura{
    public Plataforma(float x, float y, List<Sprite> list) {
        super(x,y);
        solido=true;
        this.sprites = list;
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
    public List<Sprite> get_sprites(){
        return this.sprites;
    }
    public float get_pos_x(){
        return posX;
    }

    @Override
    public float get_pos_y() {
        return posY;
    }
}
