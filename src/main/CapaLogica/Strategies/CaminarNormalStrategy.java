package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

public class CaminarNormalStrategy implements CaminarStrategy {
    protected Direccion direccion;

    public CaminarNormalStrategy(Direccion direccion) {
        this.direccion = direccion;
    }

    public void ejecutar(Jugador jugador, Direccion direccion) {
        jugador.setDireccionActual(direccion);
        jugador.spriteAutomatico(EstadoEntidad.CAMINANDO);

        /*if(direccion == Direccion.IZQUIERDA) {
            jugador.setSpriteActual(new Sprite("resources/Assets/Sprites/Jugador/nick_quieto_izq.png"));
            System.out.println("caminar izquierda");
        }
        else {
            jugador.setSpriteActual(new Sprite("resources/Assets/Sprites/Jugador/nick_quieto.png"));
            System.out.println("caminar derecha");
        }*/


        float desplazamiento;
        int multiplicadorDireccion = 1;

        if(direccion==Direccion.IZQUIERDA) {
            multiplicadorDireccion = -1;
        }

        //desplazamiento = (multiplicadorDireccion * jugador.getVelocidadMovimiento());
        desplazamiento = (multiplicadorDireccion * 3);

        jugador.setPosX(jugador.getPosX() + desplazamiento);
    }

}