package CapaLogica.Estados.Jefes;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public abstract class EstadoJefe {
    protected Jefe miJefe;

    protected EstadoJefe() {
        
    }
    public void setJefe(Jefe j){
        if (miJefe != null) {
            throw new IllegalStateException("Jefe ya asignado!");
        }

        miJefe=j;
    }

    public Jefe getJefe() {
        return miJefe;
    }
    
    public abstract void entrar();
    public abstract void salir();
    public abstract void saltar();
    public abstract void morir();

    public abstract void aceptarImpacto(Proyectil p);

    public abstract void impactarJugador(Jugador j);

    public abstract void aumentarNieve(int fuerza);
    
    public abstract void actualizar(float deltaTime);

    public abstract void colisionarCon(Jefe otroJefe);

    public abstract void colisionarCon(BolaDeNieve b);

    public abstract void colisionarCon(Proyectil p);

    public abstract void colisionarCon(Plataforma p);

    public abstract void colisionarCon(Pared p);

   public abstract void colisionarCon(Jugador j);

    public abstract void colisionarCon(ParedDestructible p);

    public abstract void noHayColisiones();
}
