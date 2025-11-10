package EntidadesJuego.PowerUp;


public abstract class Pocion extends PowerUp {
    protected float tiempoEfecto;
    protected static final int puntos = 300;

    public Pocion(float[] posiciones) {
        super(posiciones);
        setRelevanteEnPasajeDeNivel(true);
        System.out.println("pocion relevante en pasaje de nivel: " + relevanteEnPasajeDeNivel);
    }
}
