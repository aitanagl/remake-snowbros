package EntidadesJuego.Estructura;

import java.awt.Rectangle;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import Grafica.ConstantesVistas; 
import EntidadesJuego.Personaje.Jugador;

public class PlataformaMovil extends Plataforma {
    
    protected static final int puntos = 200;
    private static final float velocidadMovimiento = 7f; 
    private boolean primeraVez;
    
    private float ultimoDesplazamiento; 

    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        this.primeraVez = true;
        this.spriteActual = fabricasprites.crearPlataformaMovil();
        
        this.ancho = spriteActual.getWidth();
        this.alto = spriteActual.getHeight();
        this.hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void actualizar(float deltaTime) {
        this.ultimoDesplazamiento = (direccionActual == Direccion.DERECHA)
                ? velocidadMovimiento * deltaTime
                : -velocidadMovimiento * deltaTime;

        float futuraX = this.posX + ultimoDesplazamiento;
        float futuroExtremoDerecho = futuraX + this.ancho;

        if (futuraX < 0 || futuroExtremoDerecho > ConstantesVistas.PANEL_ANCHO) {
            direccionActual = (direccionActual == Direccion.DERECHA) 
                            ? Direccion.IZQUIERDA 
                            : Direccion.DERECHA;
            this.ultimoDesplazamiento = 0; 
        } else {
            this.posX += ultimoDesplazamiento;
        }

        actualizarHitbox();

        notificarObserverGrafico();
        notificarObserverMovimiento();
    }

    @Override
    public void aplicarEfecto(Jugador j) {
        j.setPosX(j.getPosX() + this.ultimoDesplazamiento);
        
        j.setPosY(this.posY - j.getAlto());
        j.actualizarHitbox();
        
        j.setEnSuelo(true);
        j.setEnPlataformaResbaladiza(false);
        
        //if (j.getClaveSkinActual().equals(ClaveSkinEntidad.CAYENDO)) {
            j.spriteAutomatico(ClaveSkinEntidad.QUIETO);
        //}
        
        j.notificarObserverGrafico();

        if (primeraVez) {
            j.aumentarPuntaje(puntos);
            primeraVez = false;
        }

        soportaEntidades = true;
    }

    public void colisionarCon(Plataforma p){
        direccionActual = (direccionActual == Direccion.DERECHA) 
                            ? Direccion.IZQUIERDA 
                            : Direccion.DERECHA;
    }
}