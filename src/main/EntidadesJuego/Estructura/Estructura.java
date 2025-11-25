package EntidadesJuego.Estructura;

import java.util.ArrayList;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;

public abstract class Estructura extends EntidadJuego {
    protected boolean destructible;
    protected boolean soportaEntidades;
    

    public Estructura(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    private void inicializarAtributos() {
        this.activo = true;
        this.destructible = false;
        this.observadoresGrafico = new ArrayList<>();
        this.sprites = new ArrayList<>();
        actualizarHitbox();
        this.soportaEntidades=false;
        this.direccionActual=Direccion.DERECHA;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoEstructura(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public boolean isDestructible() {
        return destructible;
    }
    
    public void setDestructible(boolean destructible) {
        this.destructible = destructible;
    }

    public boolean isSoportaEntidades() {
        return soportaEntidades;
    }

    public void setSoportaEntidades(boolean soportaEntidades) {
        this.soportaEntidades = soportaEntidades;
    }

    @Override
    public void colisionarCon(EntidadJuego e) {}

    @Override
    public void colisionarCon(Enemigo enemigo) {}

    @Override
    public void colisionarCon(Jefe j) {}

    @Override
    public void colisionarCon(Proyectil proyectil) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(Estructura e) {}

    @Override
    public void colisionarCon(Plataforma plataforma) {}

    @Override
    public void colisionarCon(Escalera e) {}

    @Override
    public void colisionarCon(Pared pared) {}

    @Override
    public void colisionarCon(Jugador jugador) {}

    @Override
    public void noHayColisiones() {}
    
    @Override   
    public boolean isSolido(){
        return true;
    }
}
