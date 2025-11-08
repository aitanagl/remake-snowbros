package EntidadesJuego.PowerUp;


public abstract class Pocion extends PowerUp {
    protected float tiempoEfecto;
    protected static final int puntos = 300;

    public Pocion(float[] posiciones) {
        super(posiciones);
    }
}
