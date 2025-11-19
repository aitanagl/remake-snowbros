package CapaLogica.Estados.Jefes;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoMuriendoJefe extends EstadoJefe {

    public EstadoMuriendoJefe() {}

    @Override
    public void entrar() {
        getJefe().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
        Jugador.getInstance().aumentarPuntaje(getJefe().getPuntosAlEliminar());
        getJefe().desaparecer();
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {
    }

    @Override
    public void morir() {}

    @Override
    public void aceptarImpacto(Proyectil p) {}

    @Override
    public void impactarJugador(Jugador j) {}

    @Override
    public void aumentarNieve(int fuerza) {}

    @Override
    public void actualizar(float deltaTime) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {}

    @Override
    public void colisionarCon(Proyectil p){}

    @Override
    public void colisionarCon(Jefe otroJefe) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(Jugador j) {}

    @Override
    public void colisionarCon(ParedDestructible p) {}

    @Override
    public void noHayColisiones() {}
}