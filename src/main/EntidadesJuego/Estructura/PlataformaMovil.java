package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;

public class PlataformaMovil extends Plataforma {

    public PlataformaMovil(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaMovil();
         
    }

  
    public void aplicarEfecto(Jugador j){
        j.setPosX(posX-j.getAncho());
        j.setPosY(posY-j.getAlto());
        //estado caida falso
    }
    
}
