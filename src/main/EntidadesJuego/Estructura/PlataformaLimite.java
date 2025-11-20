package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class PlataformaLimite extends Plataforma {

    public PlataformaLimite(float[] posiciones) {
        super(posiciones);
    }

    @Override
    public void aplicarEfecto(Enemigo e) {
        super.aplicarEfecto(e);
        cambiarDireccion(e);
    }    

    @Override
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }
}