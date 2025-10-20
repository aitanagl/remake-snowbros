package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;

public class Pared extends Estructura{

    public Pared(float x, float y){
        super(x, y);
        solido=true;
        destructible=false;
    }
    @Override
    public void actualizar() {
    }

    @Override
    public void colisionarCon(Jugador j) {
    }

    @Override
    public void colisionarCon(Enemigo e) {
    }

    @Override
    public void colisionarCon(PowerUp p) {
    }

    @Override
    public void colisionarCon(Plataforma p) {
    }

    @Override
    public void colisionarCon(Obstaculo o) {
    }

    @Override
    public void colisionarCon(Proyectil p) {
    }
}
