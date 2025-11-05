package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;

public abstract class EstadoJugador {
    protected Jugador jugador;

    protected EstadoJugador() {
    }

    
    public void setJugador(Jugador j) {
        this.jugador = j;
    }

   
    protected Jugador getJugador() {
        if (jugador == null) {
            throw new IllegalStateException(
                "ERROR: Jugador no asignado al estado " + this.getClass().getSimpleName() + 
                ". Asegúrate de llamar setJugador() o usar cambiarEstadoJugador() correctamente."
            );
        }
        return jugador;
    }
    public abstract void caminar(Direccion dire);
    public abstract void disparar(DisparoListener disparoListener);
    public abstract void entrar(); //seteos de cambio de estado
    public abstract void salir();
    public abstract void saltar();
    public abstract void actualizar();
    public abstract void recibirDaño();
    public abstract void bailar(String codigo);
    public abstract void colisionarCon(Enemigo e);
    public abstract void colisionarCon(Proyectil p);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(PowerUp p);
    public abstract void colisionarCon(Pared p);
    public abstract void noHayColisiones();
}