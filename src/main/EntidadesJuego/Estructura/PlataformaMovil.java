package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class PlataformaMovil extends Plataforma {
    protected static final int puntos = 200;
    private static final float velocidadEmpuje=2f;
    private Direccion direccionMovimiento;


    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaMovil();
         
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
    }

    public void actualizar(){
        float desplazamiento = (direccionMovimiento == Direccion.DERECHA) ? velocidadEmpuje : -velocidadEmpuje;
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
        j.setPosX(posX-j.getAncho());
        j.setPosY(posY-j.getAlto());
        //estado caida falso
    }
    
}
