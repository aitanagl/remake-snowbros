package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;

public abstract class EstadoJugador {
    protected Jugador jugador;

    protected EstadoJugador() {
    }

    protected Jugador getJugador() {
        if (jugador == null) {
            jugador = Jugador.getInstance();
            if (jugador == null) {
                throw new IllegalStateException("Jugador no ha sido inicializado!");
            }
        }
        return jugador;
    }
    
    public abstract void caminar(Direccion dire);
    public abstract void disparar(DisparoListener disparoListener);
    public abstract void entrar();
    public abstract void salir();
    public abstract void saltar();
    public abstract void actualizar(float deltaTime);
    public abstract void jugadorQuieto();
    public abstract void recibirDaño();
    public abstract void bailar(String codigo);
    public abstract void aplicarPocionRoja(int incrementoFuerza);
    public abstract void aplicarPocionAzul(float incrementoVelocidad, float tiempoEfecto);
    public abstract void colisionarCon(Enemigo e);
    public abstract void colisionarCon(BolaDeNieve b);
    public abstract void colisionarCon(Proyectil p);
    public abstract void colisionarCon(Plataforma p);
    public abstract void colisionarCon(Trampa p);
    public abstract void colisionarCon(Escalera p);
    public abstract void colisionarCon(PowerUp p);
    public abstract void colisionarCon(Pared p);
    public abstract void colisionarCon(PlataformaMovil p);
    public abstract void noHayColisiones();
}