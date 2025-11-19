package EntidadesJuego.Estructura;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;

public class PlataformaResbaladizaLimite extends PlataformaResbaladiza {

    public PlataformaResbaladizaLimite(float[] posiciones) {
        super(posiciones);
    }

    @Override
    public void aplicarEfecto(Enemigo e) {
        super.aplicarEfecto(e);

        Direccion nuevaDir = (e.getDireccionActual()==Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;

        e.setDireccionActual(nuevaDir);
    }    
}