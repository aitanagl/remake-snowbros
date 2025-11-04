package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;

public class PlataformaResbaladiza extends Plataforma {

    
    public PlataformaResbaladiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaResbaladiza();
         
    }
    
    public void aplicarEfecto(Jugador j){
        float velocidad= j.getVelocidadMovimiento();
        j.setVelocidadMovimiento(velocidad-5); //harcodeado
    }

}
