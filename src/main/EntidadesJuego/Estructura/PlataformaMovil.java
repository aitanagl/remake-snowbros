package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class PlataformaMovil extends Estructura {
    protected static final int puntos = 200;
    private static final float velocidadMovimiento=5f;
    private boolean primeraVez;


    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaMovil();
         
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        primeraVez = true;
    }

    public void actualizar(){
        float desplazamiento = (direccionActual == Direccion.DERECHA) ? -velocidadMovimiento : velocidadMovimiento;
        float nuevaPosX = this.getPosX() + desplazamiento*0.016f;

        int multiplicadorDireccion = (direccionActual == Direccion.IZQUIERDA) ? -1 : 1;

        float resultado = nuevaPosX + ((this.getSpriteActual().getWidth())*multiplicadorDireccion);
        
        if(resultado > 0 && resultado < ConstantesVistas.PANEL_ANCHO)
            this.setPosX(nuevaPosX); 
        if(posX<=5 || posX>=ConstantesVistas.PANEL_ANCHO-5){
            direccionActual=(direccionActual==Direccion.DERECHA)? Direccion.IZQUIERDA: Direccion.DERECHA;
        }
        notificarObserverGrafico();
        notificarObserverMovimiento();
        
    }

    public void colisionarCon(Plataforma p){
        direccionActual = (direccionActual == Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;
    }

    public void colisionarCon(Jugador j){
        j.colisionarCon(this);
        primeraVez=false;
    }
    public void aplicarEfecto(Jugador j){
        if(primeraVez){
            System.out.println("sume 200 ptos plataforma");
            j.aumentarPuntaje(puntos);
            primeraVez = false;
        }
        j.setPosX(posX-j.getAncho());
        j.setPosY(posY-j.getAlto());
        j.actualizarHitbox();  //Actualizar hitbox después de cambiar posición
        j.notificarObserverGrafico();
        soportaEntidades = true;
    }
}
