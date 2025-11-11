package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class PlataformaMovil extends Plataforma {
    protected static final int puntos = 200;
    private static final float velocidadMovimiento=0.5f;
    private Direccion direccionMovimiento;
    private boolean primeraVez;


    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaMovil();
         
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
        primeraVez = true;
    }

    public void actualizar(){
        float desplazamiento = (direccionMovimiento == Direccion.DERECHA) ? velocidadMovimiento : -velocidadMovimiento;
        float nuevaPosX = this.getPosX() + desplazamiento;

        int multiplicadorDireccion = (direccionMovimiento == Direccion.IZQUIERDA) ? -1 : 1;

        float resultado = nuevaPosX + ((this.getSpriteActual().getWidth())*multiplicadorDireccion);
        
        if(resultado > 0 && resultado < ConstantesVistas.PANEL_ANCHO)
            this.setPosX(nuevaPosX); 
        
    }

    public void colisionarCon(Plataforma p){
        direccionMovimiento = (direccionMovimiento == Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;
    }

    @Override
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
