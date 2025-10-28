package EntidadesJuego.Estructura;

import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;

public class Plataforma extends Estructura{
    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        
        solido=true;
        
    }

   
    
    public void actualizar(){

    }

    
    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY-j.getAlto());
        //j.cambiarEstadoDeCaida
        soportaEntidades=true;
    }
    
}
