package CapaLogica.Estados.Enemigos;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public abstract class EstadoEnemigo {
    protected Enemigo miEnemigo;

    protected EstadoEnemigo() {
        
    }
    public void setEnemigo(Enemigo e){
        if (miEnemigo != null) {
            throw new IllegalStateException("Enemigo ya asignado!");
        }
        miEnemigo=e;
    }
    public abstract void entrar();
    public abstract void salir();
    public abstract void saltar();

    //impacto
    public abstract void aceptarImpacto(Proyectil p);
    public abstract void impactarJugador(Jugador j);
    public abstract void aumentarNieve(int fuerza);
    
    public abstract void actualizar();
    
    public abstract void colisionarCon(EntidadJuego e);
    public abstract void colisionarCon(Enemigo otroEnemigo);
    public abstract void colisionarCon(BolaDeNieve b);
    public abstract void colisionarCon(PowerUp powerup);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(Pared p);
    public abstract void colisionarCon(Jugador j);
    public abstract void colisionarCon(ParedDestructible p);
    public abstract void noHayColisiones();

    //comportamiento 
    public abstract void patrullar();
    public abstract void perseguir();
}
