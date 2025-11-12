package Juego.Nivel;

import java.time.Duration;



public class ConfiguracionNivel {
    protected int dificultad;
    protected int numeroEnemigos;
    protected Duration tiempoLimite;
    protected float probabilidadPowerUp;
    protected float velocidadEnemigos;
    protected int vidaEnemigos;
    public ConfiguracionNivel(){
        dificultad=1;
        numeroEnemigos=5;
        tiempoLimite=Duration.ofMinutes(2);
        probabilidadPowerUp=50; 
        velocidadEnemigos=2;
        vidaEnemigos=100;
    }
    public void aplicarDificultad(int masDificultad){
        dificultad+=masDificultad;
        numeroEnemigos*=dificultad;
        tiempoLimite=tiempoLimite.dividedBy(dificultad);
        probabilidadPowerUp/=dificultad;
        velocidadEnemigos*=dificultad;
        vidaEnemigos*=dificultad;
    }
    public void visitarEnemigos(){
        //TODO: implementar
    }
}
