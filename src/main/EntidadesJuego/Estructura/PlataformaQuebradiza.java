package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;

public class PlataformaQuebradiza extends Plataforma {
    protected float tiempoHastaDesaparecer;
    protected static final int puntos = 300;

    public PlataformaQuebradiza(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataformaQuebradiza();
         
    }
    

    public void desaparecer(){
        //si paso cierto tiempo, despues de ser pisado, desaparece
        solido=false;
    }
    public void aplicarEfecto(Jugador j){
        j.setPosY(posY-j.getAlto());
        desaparecer();
        //cambiar estado jugador
    }
}
