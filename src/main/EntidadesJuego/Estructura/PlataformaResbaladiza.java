package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;

public class PlataformaResbaladiza extends Plataforma {
    private float velocidadResbaladiza;
    
    public PlataformaResbaladiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaResbaladiza();

        Jugador jugador = Jugador.getInstance();
        velocidadResbaladiza = jugador.getVelocidadMovimiento() - 50.0f;

        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public boolean esResbaladiza() {
        return true;
    }

    @Override
    public void aplicarEfecto(Jugador j){
        j.setEnSuelo(true);
        j.setEnPlataformaResbaladiza(true);
        
        ClaveSkinEntidad clave = j.getClaveSkinActual();

        
        j.spriteAutomatico(ClaveSkinEntidad.CORRIENDO);
        
        soportaEntidades = true;
        j.setVelocidadMovimiento(velocidadResbaladiza);
        j.actualizarHitbox();
        j.notificarObserverGrafico();
    }

}
