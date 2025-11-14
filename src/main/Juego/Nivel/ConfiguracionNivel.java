package Juego.Nivel;


public class ConfiguracionNivel {
    protected int dificultad;
    protected int numeroEnemigos;
    protected float probabilidadPowerUp;
    protected float velocidadEnemigos;
    protected int vidaEnemigos;

    public ConfiguracionNivel(){
        dificultad=1;
        numeroEnemigos=5;
        probabilidadPowerUp=50; 
        velocidadEnemigos=2;
        vidaEnemigos=100;
    }

    public void aplicarDificultad(int masDificultad){
        dificultad+=masDificultad;
        numeroEnemigos*=dificultad;
        probabilidadPowerUp/=dificultad;
        velocidadEnemigos*=dificultad;
        vidaEnemigos*=dificultad;
    }
}
