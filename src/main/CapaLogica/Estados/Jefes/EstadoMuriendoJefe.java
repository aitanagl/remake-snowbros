package CapaLogica.Estados.Jefes;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Helpers.SoundManager;

public class EstadoMuriendoJefe extends EstadoJefe {
    protected float contadorMuerte;
    protected final float maxTiempoMuerte = 2f;

    public EstadoMuriendoJefe() {}

    @Override
    public void entrar() {
        getJefe().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
        Jugador.getInstance().aumentarPuntaje(getJefe().getPuntosAlEliminar());
        SoundManager.playSound(this.toString(), "bossdeath.wav");
        contadorMuerte = 0;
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
    public void actualizar(float deltaTime) {
        contadorMuerte += getJefe().getDeltaLimitado(deltaTime);
        if(contadorMuerte>=maxTiempoMuerte) {
            getJefe().desaparecer();
        }
    }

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