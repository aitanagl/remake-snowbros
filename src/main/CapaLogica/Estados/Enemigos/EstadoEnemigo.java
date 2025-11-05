package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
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

    protected EstadoEnemigo(Enemigo e) {
        miEnemigo = e;
    }
    
    public abstract void entrar();
    public abstract void salir();
    public abstract void saltar();

    public abstract void aceptarImpacto(Proyectil p);

    public abstract void impactarJugador(Jugador j);

    public abstract void aumentarNieve(int fuerza);
    
   
    
    public abstract void cambiarEstado(ClaveSkinEntidad nuevoEstado);

    public abstract void morir();
    
    public abstract void actualizar();
    
    /*private void aplicarGravedad() {
        posY += 2; 
    }*/
    
    public abstract void colisionarCon(EntidadJuego e);

    public abstract void colisionarCon(Enemigo otroEnemigo);


    public abstract void colisionarCon(BolaDeNieve b);

    public abstract void colisionarCon(PowerUp powerup);

    public abstract void colisionarCon(Plataforma p);

    public abstract void colisionarCon(Pared p);

   public abstract void colisionarCon(Jugador j);

    public abstract void colisionarCon(ParedDestructible p);


    public abstract void noHayColisiones();
}
