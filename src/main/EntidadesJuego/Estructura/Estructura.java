package EntidadesJuego.Estructura;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.util.ArrayList;

public abstract class Estructura extends EntidadJuego {
    protected boolean solido;
    protected boolean destructible;
    protected boolean soportaEntidades;
    

    public Estructura(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }


    private void inicializarAtributos() {
        this.activo = true;
        this.solido = true;
        this.destructible = false;
        this.observadoresGrafico = new ArrayList<>();
        this.sprites = new ArrayList<>();
        actualizarHitbox();
        this.soportaEntidades=false;
        this.direccionActual=Direccion.DERECHA;
    }

    public void spriteAutomatico(ClaveSkinsEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoEstructura(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }


    public boolean isSolido() {
        return solido;
    }
    
    public void setSolido(boolean solido) {
        this.solido = solido;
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

    public void colisionarCon(Enemigo enemigo) {}

    public void colisionarCon(Proyectil proyectil) {}

    public void colisionarCon(BolaDeNieve boladenieve) {}

    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(Plataforma plataforma) {}

    public void colisionarCon(Pared pared) {}

    public void colisionarCon(Jugador jugador) {}

    public void noHayColisiones() {}
}
