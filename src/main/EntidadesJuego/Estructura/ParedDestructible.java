package EntidadesJuego.Estructura;

public class ParedDestructible extends Pared {

    protected static final int puntos = 150;

    public ParedDestructible(float[] posiciones) {
        super(posiciones);
    }
    public void desaparecer(){
       setActivo(false);
       notificarObserverGrafico();
    }
    
}
