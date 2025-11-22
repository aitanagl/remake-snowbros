package EntidadesJuego.Estructura;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Juego.EntidadJuego;

public class Escalera extends Estructura {
    
    public Escalera(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearEscalera();
    }

    @Override
    public void actualizar(float deltaTime) {
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoEstructura(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }


    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Escalera escalera) {}

    @Override
    public void colisionarCon(Enemigo e){
        if(e.getClaveSkinActual()!=ClaveSkinEntidad.BOLARODANDO){
            e.setPosY(e.getPosY()-posY+alto);
        }
        
        e.notificarObserverGrafico();
        e.notificarObserverMovimiento();
    }
    @Override
    public void colisionarCon(Jugador jugador) {
        jugador.colisionarCon(this);
    }
}
